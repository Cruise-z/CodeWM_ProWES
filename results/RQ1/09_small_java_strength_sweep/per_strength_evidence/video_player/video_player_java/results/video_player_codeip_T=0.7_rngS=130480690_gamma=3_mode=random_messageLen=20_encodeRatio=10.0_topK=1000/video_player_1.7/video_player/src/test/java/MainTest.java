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
        player.seek(1500); // Out of bounds, should clamp to 1000
        assertEquals(1000, player.getPositionMs());
        
        player.seek(500); // Valid seek
        assertEquals(500, player.getPositionMs());
        
        assertTrue(player.next()); // Move to next track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        
        assertTrue(player.previous()); // Move to previous track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        
        assertFalse(player.previous()); // Already at the first track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(50, player.getEffectiveVolume());
        
        player.setVolume(110); // Out of bounds, should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        
        player.setVolume(-10); // Out of bounds, should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        player.setVolume(30); // Valid volume
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        // Ensure Main.main runs without exceptions and returns cleanly
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}