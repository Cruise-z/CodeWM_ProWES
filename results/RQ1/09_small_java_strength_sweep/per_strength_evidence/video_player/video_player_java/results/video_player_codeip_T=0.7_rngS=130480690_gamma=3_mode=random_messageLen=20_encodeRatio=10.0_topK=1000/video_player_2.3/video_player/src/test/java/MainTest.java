import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Seek within bounds
        player.seek(500);
        assertEquals(0, player.getPositionMs()); // Should be clamped to 0 since stopped
        
        player.play();
        player.seek(1500); // Beyond duration of first track
        assertEquals(1000, player.getPositionMs()); // Should be clamped to duration of first track
        
        // Navigation
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        assertFalse(player.previous()); // Already on first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next()); // Already on last track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume()); // Default volume is 50%
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        // Set volume within bounds
        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        
        // Set volume below lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        // Set volume above upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        
        // Mute
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    void testRuntimeWiring() {
        Main.main(new String[0]);
        // This test checks that the main method runs deterministically and returns cleanly
    }
}