import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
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
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
    }

    @Test
    public void testNavigationBounds() {
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());

        player.next();
        assertEquals(1, player.getCurrentIndex()); // Cannot go beyond last track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());

        player.previous();
        assertEquals(0, player.getCurrentIndex()); // Cannot go before first track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to lower bound

        player.setVolume(110);
        assertEquals(100, player.getVolume()); // Clamped to upper bound

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // No assertion needed as main entry point does not return anything and is purely for demonstration
    }
}