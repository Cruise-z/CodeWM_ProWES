import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerLifecycle() {
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndBounds() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());
        
        player.seek(-1);
        assertEquals(0, player.getPositionMs());
        
        player.seek(3000);
        assertEquals(1000, player.getPositionMs()); // Clamped to duration of first track
    }

    @Test
    public void testNavigation() {
        player.play();
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState()); // Cannot go previous from first track
        
        player.next();
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState()); // Cannot go next from last track
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}