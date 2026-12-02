import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        clock = new Main.DeterministicClock();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo 1", 1000);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo 2", 1500);
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(t1);
        playlist.add(t2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testMainWiring() {
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        clock.advance(500);
        player.tick(clock.now());
        assertEquals(500, player.getPositionMs());

        clock.advance(600);
        player.tick(clock.now());
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo 1", player.getCurrentTrack().getTitle());

        player.seek(500);
        assertEquals(500, player.getPositionMs());

        boolean successNext = player.next();
        assertTrue(successNext);
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo 2", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());

        boolean successPrev = player.previous();
        assertTrue(successPrev);
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo 1", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());

        boolean failedPrev = player.previous();
        assertFalse(failedPrev);
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume()); // Remains muted

        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testStateMachineProgression() {
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        clock.advance(500);
        player.tick(clock.now());
        assertEquals(500, player.getPositionMs());

        clock.advance(600);
        player.tick(clock.now());
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }
}