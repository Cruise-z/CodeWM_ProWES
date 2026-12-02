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
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Clamped at duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(0L, player.seek(-100)); // Clamped to 0
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.seek(2000)); // Clamped to duration
        assertEquals(1000L, player.getPositionMs());
        assertEquals(500L, player.seek(500));
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.next(); // No effect, already at last track
        assertFalse(player.next());
        assertEquals(0, player.getCurrentIndex());

        player.previous(); // No effect, already at first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        player.next(); // Move to second track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        player.previous(); // Move back to first track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume
        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Clamped to 100
        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to 0

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainDemo() {
        Main.main(new String[0]);
        // This test checks that Main.main runs without errors and returns cleanly
    }
}