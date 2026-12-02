import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        clock = new Main.DeterministicClock();
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 5000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));
        playlist.add(new Main.MediaTrack("t3", "Demo Track 3", 7000));

        player = new Main.Player(playlist);
    }

    @Test
    public void testMainRunsDeterministically() {
        Main.main(new String[0]);
    }

    @Test
    public void testPlayerStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        clock.advance(4000);
        player.tick(clock.now());
        assertEquals(4000, player.getPositionMs());

        clock.advance(2000);
        player.tick(clock.now());
        assertEquals(6000, player.getPositionMs());

        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        assertEquals(0, player.getPositionMs());

        player.seek(6000);
        assertEquals(5000, player.getPositionMs());

        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());

        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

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
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(false, player.isMuted());

        player.unmute();
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(true, player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}