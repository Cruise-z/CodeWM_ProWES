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

        // Tick at the end stops playback
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000L, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Seek within bounds
        player.seek(1500L);
        assertEquals(1500L, player.getPositionMs());

        // Seek past bounds clamps to max duration
        player.seek(2500L);
        assertEquals(2000L, player.getPositionMs());

        // Seek before bounds clamps to min position
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot go previous beyond bounds
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot go next beyond bounds
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Volume above bounds clamps to max
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Volume below bounds clamps to min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute sets effective volume to 0
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}