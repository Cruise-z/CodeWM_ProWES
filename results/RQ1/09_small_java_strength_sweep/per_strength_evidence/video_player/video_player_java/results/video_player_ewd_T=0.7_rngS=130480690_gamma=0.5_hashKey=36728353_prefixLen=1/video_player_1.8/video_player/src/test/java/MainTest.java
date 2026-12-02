import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());
        player.tick(2000);
        assertEquals(3000L, player.getPositionMs());
        player.tick(1000);
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of the track
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(1500);
        player.seek(2500);
        assertEquals(2500L, player.getPositionMs());
        player.seek(-1000);
        assertEquals(0L, player.getPositionMs());
        player.seek(4000);
        assertEquals(3000L, player.getPositionMs()); // Duration of the first track is 3000ms
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertFalse(player.previous());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertTrue(player.next());
        assertTrue(player.next()); // This should wrap around to track 0
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of the last track
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should not throw an exception and should run deterministically");
        }
    }
}