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
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after reaching end of track
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        
        player.seek(1500); // Out of bounds, should clamp to duration of first track
        assertEquals(1000, player.getPositionMs());
        
        player.seek(500); // Within bounds
        assertEquals(500, player.getPositionMs());
        
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.previous()); // Should remain at first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        
        assertEquals(50, player.getVolume()); // Default volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(105); // Out of bounds, should clamp to 100
        assertEquals(100, player.getVolume());
        player.setVolume(-5); // Out of bounds, should clamp to 0
        assertEquals(0, player.getVolume());
        
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Volume is zero because muted
        
        player.unmute();
        assertEquals(0, player.getEffectiveVolume()); // Still zero because volume is zero
        
        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        // This test ensures that the main method runs without errors and does not have any side effects.
        // Since the main method is deterministic and does not perform IO or exits, we just call it and verify nothing breaks.
    }
}