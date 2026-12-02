import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(300);
        assertEquals(300L, player.getPositionMs());
        player.tick(800);
        assertEquals(1000L, player.getPositionMs()); // Reached end of track 1
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testSeekBounds() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.seek(-100L); // Seek below 0
        assertEquals(0L, player.getPositionMs());
        player.seek(2000L); // Seek beyond track duration
        assertEquals(1000L, player.getPositionMs()); // Duration of track 1
    }

    @Test
    void testNavigationBounds() {
        assertTrue(player.next()); // Move to track 2
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // No next track
        assertTrue(player.previous()); // Move back to track 1
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // No previous track
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Volume above max
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-20); // Volume below min
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}