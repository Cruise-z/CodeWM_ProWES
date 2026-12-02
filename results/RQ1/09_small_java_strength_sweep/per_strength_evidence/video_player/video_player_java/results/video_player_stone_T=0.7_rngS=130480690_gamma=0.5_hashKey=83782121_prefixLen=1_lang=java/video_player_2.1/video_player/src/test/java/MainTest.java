import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Track One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Track Two", 7000);
        playlist.add(track1);
        playlist.add(track2);
        player = new Player(playlist);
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
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());
        player.tick(3000);
        assertEquals(5000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(5000L, player.getDurationMs());
        assertEquals(0L, player.seek(-1000));
        assertEquals(0L, player.getPositionMs());
        assertEquals(5000L, player.seek(6000));
        assertEquals(5000L, player.getPositionMs());
        assertEquals(3000L, player.seek(3000));
        assertEquals(3000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(100, player.getVolume());
        assertEquals(50, player.setVolume(50));
        assertEquals(50, player.getVolume());
        assertEquals(0, player.setVolume(-10));
        assertEquals(0, player.getVolume());
        assertEquals(100, player.setVolume(110));
        assertEquals(100, player.getVolume());

        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}