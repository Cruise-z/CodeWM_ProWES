import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateMachine() {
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
        
        player.tick(1000); // Should not progress while paused
        assertEquals(500, player.getPositionMs());
        
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        player.seek(10000); // Out of bounds seek
        assertEquals(1000, player.getPositionMs()); // Clamped to duration
        
        player.seek(500); // Valid seek
        assertEquals(500, player.getPositionMs());
        
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end-of-track
        assertEquals(0, player.getCurrentIndex());
        
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at start of track
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.previous()); // Out of bounds previous
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        
        assertFalse(player.next()); // Out of bounds next
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        player.setVolume(120); // Out of bounds high
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        
        player.setVolume(-10); // Out of bounds low
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        player.setVolume(75); // Normal range
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{}); // Ensure main runs without exceptions
    }
}