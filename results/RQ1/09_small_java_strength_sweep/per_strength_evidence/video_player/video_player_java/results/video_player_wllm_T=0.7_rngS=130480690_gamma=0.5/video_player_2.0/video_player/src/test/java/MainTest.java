import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        player = new Main.Player(playlist);
    }

    @Test
    void testMain() {
        // This test checks that the main method runs without errors
        Main.main(new String[0]);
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
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(1500);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekBounds() {
        player.play();
        assertEquals(0L, player.getPositionMs());

        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        player.seek(2500L);
        assertEquals(2000L, player.getPositionMs()); // Clamped to track duration

        player.seek(-100L);
        assertEquals(0L, player.getPositionMs()); // Clamped to 0
    }

    @Test
    void testNavigationBounds() {
        player.play();

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());
    }

    @Test
    void testVolumeControl() {
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    void testInvalidOperations() {
        assertThrows(IllegalStateException.class, player::pause);
        player.play();
        player.stop();
        assertThrows(IllegalStateException.class, player::pause);

        player.next();
        player.stop();
        player.previous();
        player.stop();
        player.previous();
        player.stop();
    }
}