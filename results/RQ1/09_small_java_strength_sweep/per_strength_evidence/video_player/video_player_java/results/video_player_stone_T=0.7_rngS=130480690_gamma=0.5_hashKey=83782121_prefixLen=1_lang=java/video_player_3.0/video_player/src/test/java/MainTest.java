import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 1000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 1500);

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
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600);
        assertEquals(1100, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(100, player.getPositionMs());
        assertEquals(1500, player.getDurationMs());
        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1500, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testSeekClampBounds() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(1200);
        assertEquals(1200, player.getPositionMs());
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        player.seek(1600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(1500, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigationBounds() {
        assertEquals(-1, player.getCurrentIndex());
        assertTrue(player.next());
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(-1, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(-1, player.getCurrentIndex());

        player.next();
        assertEquals(0, player.getCurrentIndex());
        player.next();
        assertEquals(1, player.getCurrentIndex());

        player.stop();
        assertEquals(-1, player.getCurrentIndex());

        assertFalse(player.next());
        assertFalse(player.previous());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeMuteControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Clamp up
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamp down
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
    }
}