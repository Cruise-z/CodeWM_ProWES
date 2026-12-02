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

        player.tick(1000);
        assertEquals(1500L, player.getPositionMs()); // Reached the end of the current track

        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekBounds() {
        player.play();

        player.seek(200);
        assertEquals(200L, player.getPositionMs());

        player.seek(5000); // Out of upper bound of the current track
        assertEquals(1500L, player.getPositionMs()); // Clamped to the end of the current track
    }

    @Test
    void testNavigationNextPrevious() {
        player.play();

        assertTrue(player.next());
        assertEquals(2500L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        assertFalse(player.next()); // Reached the end of the playlist
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(0L, player.getCurrentIndex());
        assertEquals(Main.State.PAUSED, player.getState());

        assertFalse(player.previous()); // Already at the start of the playlist
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertFalse(player.next()); // Cannot navigate when stopped
        assertFalse(player.previous()); // Cannot navigate when stopped
    }

    @Test
    void testVolumeControl() {
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(-1); // Below lower bound
        assertEquals(0, player.getVolume());

        player.setVolume(150); // Above upper bound
        assertEquals(100, player.getVolume());
    }
}