import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 1500));
        playlist.add(new Main.MediaTrack("track2", "Track Two", 2500));
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testTickProgression() {
        player.play();

        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000L, player.getPositionMs()); // Reached end of first track
    }

    @Test
    void testSeekBoundsClamping() {
        player.play();

        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        player.seek(2000);
        assertEquals(2000L, player.getPositionMs()); // Clamped to track duration

        player.seek(2500);
        assertEquals(2000L, player.getPositionMs()); // Clamped to track duration

        player.seek(-100);
        assertEquals(0L, player.getPositionMs()); // Clamped to start
    }

    @Test
    void testNavigationNextPreviousBoundsResetStop() {
        player.play();

        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals("track2", player.getCurrentTrack().getId());

        assertFalse(player.next());

        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals("track1", player.getCurrentTrack().getId());

        assertFalse(player.previous());
    }

    @Test
    void testVolumeControlMuteUnmute() {
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());

        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(true, player.isMuted());

        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());

        assertEquals(50, player.getEffectiveVolume());
    }
}