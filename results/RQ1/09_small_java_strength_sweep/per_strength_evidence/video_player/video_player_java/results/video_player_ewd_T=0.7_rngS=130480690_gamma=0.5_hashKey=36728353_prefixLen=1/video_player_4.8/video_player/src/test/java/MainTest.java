import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Main Class Tests")
class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "DemoTrack1", 1000);
        track2 = new Main.MediaTrack("t2", "DemoTrack2", 500);
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Nested
    @DisplayName("Playback state machine")
    class PlaybackStateMachine {

        @Test
        @DisplayName("should play correctly")
        void shouldPlayCorrectly() {
            player.play();
            assertEquals(Main.State.PLAYING, player.getState());
        }

        @Test
        @DisplayName("should tick correctly")
        void shouldTickCorrectly() {
            player.play();
            player.tick(200);
            assertEquals(200L, player.getPositionMs());
        }

        @Test
        @DisplayName("should clamp tick to duration")
        void shouldClampTickToBounds() {
            player.play();
            player.tick(2000);
            assertEquals(1000L, player.getPositionMs());
        }

        @Test
        @DisplayName("should stop at the end of track")
        void shouldStopAtEndOfTrack() {
            player.play();
            player.tick(2000);
            assertEquals(Main.State.STOPPED, player.getState());
        }

    }

    @Nested
    @DisplayName("Seek and Navigation")
    class SeekAndNavigation {

        @Test
        @DisplayName("should seek correctly within track bounds")
        void shouldSeekWithinBounds() {
            player.play();
            player.tick(200);
            player.seek(400);
            assertEquals(400L, player.getPositionMs());
        }

        @Test
        @DisplayName("should seek correctly to start of track")
        void shouldSeekToStart() {
            player.play();
            player.tick(200);
            player.seek(-1); // out of lower bounds
            assertEquals(0L, player.getPositionMs());
        }

        @Test
        @DisplayName("should seek correctly to end of track")
        void shouldSeekToEnd() {
            player.play();
            player.tick(200);
            player.seek(2000000000L); // out of higher bounds
            assertEquals(1000L, player.getPositionMs());
        }

        @Test
        @DisplayName("should navigate to next track correctly")
        void shouldNavigateToNextTrack() {
            player.play();
            player.tick(2000);
            player.next();
            assertEquals(2L, player.getCurrentTrack().getDurationMs());
            assertEquals(0L, player.getPositionMs());
            assertEquals(Main.State.PLAYING, player.getState());
        }

        @Test
        @DisplayName("should navigate to previous track correctly")
        void shouldNavigateToPreviousTrack() {
            player.setCurrentIndex(1); // simulate being on track 2
            player.tick(200);
            player.previous();
            assertEquals(1000L, player.getCurrentTrack().getDurationMs());
            assertEquals(0L, player.getPositionMs());
            assertEquals(Main.State.PLAYING, player.getState());
        }

    }

    @Nested
    @DisplayName("Volume control")
    class VolumeControl {

        @Test
        @DisplayName("should set and clamp volume correctly")
        void shouldSetAndClampVolumeCorrectly() {
            player.setVolume(30);
            assertEquals(30, player.getVolume());

            player.setVolume(-30);
            assertEquals(0, player.getVolume());

            player.setVolume(200);
            assertEquals(100, player.getVolume());
        }

        @Test
        @DisplayName("should mute/unmute")
        void shouldMuteUnmute() {
            player.setVolume(30);
            player.mute();
            assertTrue(player.isMuted());
            assertEquals(0, player.getEffectiveVolume());

            player.unmute();
            assertFalse(player.isMuted());
            assertEquals(30, player.getEffectiveVolume());
        }

    }

}