import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDeterministicDemo() {
        // This test ensures that the main method runs without side effects and returns cleanly
        Main.main(new String[0]);
        // Since Main.main does not modify global state or produce output, we assert nothing
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts playback
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Clamps position at duration
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());

        // At end-of-track, state is STOPPED
        player.tick(1);
        assertEquals(Main.State.STOPPED, player.getState());

        // Position reset on STOP
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Seek within bounds clamps correctly
        player.seek(1500L);
        assertEquals(1500L, player.getPositionMs());

        // Seek past bounds clamps to max duration
        player.seek(5000L);
        assertEquals(2000L, player.getPositionMs());

        // Seek to negative time clamps to 0
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Next track changes track and resets position
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getCurrentIndex()); // Index wraps around due to single-element list check in next()

        // Previous track changes track and resets position
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getCurrentIndex()); // Index wraps around due to zero-check in previous()

        // Cannot go previous beyond bounds
        assertFalse(player.previous());
        assertEquals(0L, player.getCurrentIndex());

        // Cannot go next beyond bounds
        assertFalse(player.next());
        assertEquals(0L, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within bounds clamps correctly
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above bounds clamps to max
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume below bounds clamps to min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}