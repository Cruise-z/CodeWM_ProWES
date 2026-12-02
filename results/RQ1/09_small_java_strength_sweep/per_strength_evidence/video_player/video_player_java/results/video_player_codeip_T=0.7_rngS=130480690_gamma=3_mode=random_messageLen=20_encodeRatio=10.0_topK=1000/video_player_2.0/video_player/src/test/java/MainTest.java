import org.junit.jupiter.api.Test;
import java.util.Arrays;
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
        
        player.tick(1000); // Should not progress because paused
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
        assertEquals(0, player.getCurrentIndex());
        
        player.seek(1500); // Should clamp to 1000
        assertEquals(1000, player.getPositionMs());
        
        player.seek(-500); // Should clamp to 0
        assertEquals(0, player.getPositionMs());
        
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        assertFalse(player.previous()); // Should stay at 0
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.next());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        player.seek(2500); // Should clamp to 2000
        assertEquals(2000, player.getPositionMs());
        
        player.stop();
        assertTrue(player.next()); // Should stop at track 2, position 0
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        player.setVolume(105); // Should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        
        player.setVolume(-5); // Should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainMethod() {
        // This test checks that Main.main completes without exceptions
        Main.main(new String[]{});
        // Since the main method is just a demo, we can't assert anything specific here
        // but we ensure it doesn't throw any exceptions.
    }
}