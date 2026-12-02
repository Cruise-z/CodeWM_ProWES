import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        
        Main.Player player = new Main.Player(playlist);
        
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500); // Position should not change when paused
        assertEquals(500, player.getPositionMs());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        
        Main.Player player = new Main.Player(playlist);
        
        player.seek(-100); // Seek less than 0
        assertEquals(0, player.getPositionMs());
        player.seek(2000); // Seek greater than duration
        assertEquals(1000, player.getPositionMs());
        player.seek(500); // Valid seek
        assertEquals(500, player.getPositionMs());
        
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
        
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.previous()); // Cannot go before first track
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.next());
        player.next();
        assertFalse(player.next()); // Cannot go after last track
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        
        player.setVolume(-10); // Volume less than 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        player.setVolume(105); // Volume greater than 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        
        player.setVolume(50); // Valid volume
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainMethod() {
        // This test ensures that Main.main() runs deterministically and returns cleanly
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}