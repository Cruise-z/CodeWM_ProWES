import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000L));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000L));
        player = new Main.Player(playlist);
    }

    @Test
    public void testRuntimeWiring() {
        assertNotNull(player);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
    }

    @Test
    public void testPlaybackStateMachine() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1000L);
        assertEquals(1000L, player.getPositionMs());

        player.tick(3000L);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000L, player.getPositionMs());

        player.play();
        player.tick(4000L);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(4000L, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(2500L);
        assertEquals(2500L, player.getPositionMs());

        player.seek(-1L);
        assertEquals(0L, player.getPositionMs());

        player.seek(5000L);
        assertEquals(3000L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(4000L, player.getDurationMs());

        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000L, player.getDurationMs());

        assertFalse(player.previous());
        assertFalse(player.next());
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}