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
        Main.main(new String[]{});
    }

    @Test
    public void testStateMachineProgression() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        clock.advance(4000);
        player.tick(clock.now());
        assertEquals(4000, player.getPositionMs());

        clock.advance(2000);
        player.tick(clock.now());
        assertEquals(6000, player.getPositionMs());

        clock.advance(1000);
        player.tick(clock.now());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        assertEquals(0, player.getPositionMs());

        player.seek(6000);
        assertEquals(6000, player.getPositionMs());

        player.seek(7500);
        assertEquals(5000, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        while (player.next()) {}

        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 3", player.getCurrentTrack().getTitle());

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 3", player.getCurrentTrack().getTitle());

        while (player.previous()) {}

        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(101);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}