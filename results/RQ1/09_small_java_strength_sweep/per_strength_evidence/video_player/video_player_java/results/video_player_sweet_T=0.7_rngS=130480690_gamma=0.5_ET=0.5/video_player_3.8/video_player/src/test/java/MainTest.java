import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // This test ensures that the Main.main() method runs without errors
        // and sets up the player correctly.
        Main.main(new String[]{});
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
        assertEquals(Main.State.PLAYING, player.getState());

        // Clamps position at duration
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Stopped after end-of-track
        player.play();
        player.tick(4000);
        assertEquals(Main.State.STOPPED, player.getState());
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

        // Seek less than 0 clamps to 0
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Seek greater than duration clamps to duration
        player.seek(2500L);
        assertEquals(2000L, player.getPositionMs());

        // Next and Previous bounds
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.previous()); // No previous track
        assertEquals(0L, player.getPositionMs());
        assertTrue(player.next());
        assertTrue(player.next()); // Move to second track
        assertFalse(player.next()); // No next track
        assertEquals(0L, player.getPositionMs());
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
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute restores original volume
        player.unmute();
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Clamps volume less than 0 to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Clamps volume greater than 100 to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}