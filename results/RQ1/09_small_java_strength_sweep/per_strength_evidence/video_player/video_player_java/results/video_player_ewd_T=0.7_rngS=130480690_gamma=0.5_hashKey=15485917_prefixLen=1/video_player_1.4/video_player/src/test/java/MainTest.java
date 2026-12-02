import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private MediaTrack track1;
    private MediaTrack track2;
    private Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testMainFunctionality() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndBounds() {
        player.play();
        player.seek(1500);
        assertEquals(1000, player.getPositionMs()); // Clamped to duration
        
        player.seek(-100);
        assertEquals(0, player.getPositionMs()); // Clamped to lower bound
        
        player.seek(500);
        assertEquals(500, player.getPositionMs());
    }

    @Test
    public void testNavigation() {
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        
        assertFalse(player.previous()); // At beginning, cannot go previous
        assertFalse(player.next()); // At end, cannot go next
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Clamped to upper bound
        
        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to lower bound
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}