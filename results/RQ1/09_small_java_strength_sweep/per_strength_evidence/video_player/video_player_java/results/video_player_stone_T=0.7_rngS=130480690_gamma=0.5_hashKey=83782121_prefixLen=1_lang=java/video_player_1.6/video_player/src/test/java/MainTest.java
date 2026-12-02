import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600); // Should clamp to 1000ms
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after reaching end of track
    }

    @Test
    public void testSeekClamping() {
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(-100); // Should clamp to 0ms
        assertEquals(0, player.getPositionMs());
        player.seek(2000); // Should clamp to 1000ms
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous()); // Should not go previous from first track
        assertTrue(player.next()); // Should go to second track
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous()); // Should go back to first track
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.next()); // Should not go next from last track
        assertEquals(1, player.getCurrentIndex());
        player.stop();
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(120); // Should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(-10); // Should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}