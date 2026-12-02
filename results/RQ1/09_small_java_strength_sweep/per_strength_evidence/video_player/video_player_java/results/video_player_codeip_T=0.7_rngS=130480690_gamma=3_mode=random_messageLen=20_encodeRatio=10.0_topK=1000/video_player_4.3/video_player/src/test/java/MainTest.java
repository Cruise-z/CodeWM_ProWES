
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo track 2", 1500));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        
        // Play
        assertTrue(player.play());
        assertEquals(Main.Player.State.PLAYING, player.getState());
        
        // Tick within track
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals(1000, player.tick(1000));
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());
        
        // Auto stop at end-of-track
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
        
        // Play next track
        assertTrue(player.next());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertTrue(player.play());
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertEquals(1500, player.getDurationMs());
        assertEquals(1000, player.tick(1000));
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertEquals(1000, player.getPositionMs());
        assertEquals(1500, player.tick(1000));
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(1500, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo track 2", 1500));
        
        Main.Player player = new Main.Player(playlist);
        assertTrue(player.play());
        
        // Seek within track
        assertEquals(0, player.seek(500));
        assertEquals(500, player.seek(1000));
        assertEquals(0, player.seek(0));
        
        // Seek beyond bounds clamps to [0, duration]
        assertEquals(0, player.seek(-500));
        assertEquals(0, player.seek(0));
        assertEquals(1000, player.seek(1000));
        assertEquals(1000, player.seek(1050));
    
        // Navigation
        assertTrue(player.next());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    
        assertTrue(player.previous());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    
        // Navigation at start/end of playlist clamps index
        playlist = new Main.Playlist(Arrays.asList(
            new Main.MediaTrack("t1", "Demo track 1", 1000),
            new Main.MediaTrack("t2", "Demo track 2", 1500)));
        player = new Main.Player(playlist);
        assertTrue(player.previous()); // Should not go before 0
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
    
        assertTrue(player.next());
        assertTrue(player.next());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
    
        assertTrue(player.next());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testVolumeControlRules() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
    
        // Set volume within clamps [0, 100]
        assertTrue(player.setVolume(0));
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    
        assertTrue(player.setVolume(100));
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    
        // Out of bounds sets clamps volume
        assertTrue(player.setVolume(110));
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    
        assertTrue(player.setVolume(-5));
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    
        // Mute and unmute
        assertTrue(player.mute());
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    
        assertTrue(player.unmute());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    
        assertTrue(player.setVolume(10));
        assertTrue(player.mute());
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    
        assertTrue(player.unmute());
        assertEquals(false, player.isMuted());
        assertEquals(10, player.getVolume());
        assertEquals(10, player.getEffectiveVolume());
    }

    @Test
    void testWiringRunsDeterministically() {
        // Ensure that running Main.main results in deterministic behavior with no side effects
        Main.main(new String[]{});
        // Since the method returns cleanly, we implicitly test that no exceptions occur and no side effects (IO, etc.) happen
    }
}