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
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekAndClamp() {
        player.play();
        player.seek(1500); // beyond track duration
        assertEquals(1000, player.getPositionMs()); // should clamp to duration
        
        player.seek(-100); // below zero
        assertEquals(0, player.getPositionMs()); // should clamp to zero
    }

    @Test
    public void testNavigation() {
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        
        assertFalse(player.previous()); // cannot go before the first track
        assertEquals(0, player.getCurrentIndex());
        
        player.next();
        player.next();
        assertFalse(player.next()); // cannot go past the last track
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.setVolume(120); // above max
        assertEquals(100, player.getVolume());
        
        player.setVolume(-10); // below min
        assertEquals(0, player.getVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // still zero since we set it before
        
        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());
        
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}