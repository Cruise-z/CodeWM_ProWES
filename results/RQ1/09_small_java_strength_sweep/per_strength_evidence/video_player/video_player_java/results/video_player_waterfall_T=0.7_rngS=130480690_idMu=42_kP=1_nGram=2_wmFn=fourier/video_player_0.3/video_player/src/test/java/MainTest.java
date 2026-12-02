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
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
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
        assertEquals(1000L, player.getPositionMs()); // Clamped at duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        player.seek(1500);
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());

        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());

        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}