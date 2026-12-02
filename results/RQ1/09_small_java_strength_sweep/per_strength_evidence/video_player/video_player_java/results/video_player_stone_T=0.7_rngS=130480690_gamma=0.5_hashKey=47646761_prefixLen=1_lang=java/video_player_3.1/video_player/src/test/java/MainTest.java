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
        player = new Main.Player(playlist);
    }

    @Test
    public void testMainFunctionality() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        clock.advance(2000);
        player.tick(clock.now());
        assertEquals(2000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.seek(4000);
        assertEquals(4000, player.getPositionMs());

        clock.advance(2000);
        player.tick(clock.now());
        assertEquals(6000, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndClamping() {
        assertEquals(0, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.seek(7000);
        assertEquals(0, player.getPositionMs());

        player.play();
        clock.advance(4000);
        player.tick(clock.now());
        assertEquals(4000, player.getPositionMs());

        player.seek(7000);
        assertEquals(5000, player.getPositionMs());

        clock.advance(1000);
        player.tick(clock.now());
        assertEquals(5000, player.getPositionMs());
    }

    @Test
    public void testNavigation() {
        assertEquals(-1, player.getCurrentIndex());
        assertNull(player.getCurrentTrack());

        player.next();
        assertEquals(0, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());

        player.next();
        assertEquals(1, player.getCurrentIndex());  // Cannot move past the last track

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());

        player.previous();
        assertEquals(-1, player.getCurrentIndex());  // Cannot move before the first track
        assertNull(player.getCurrentTrack());

        player.play();
        clock.advance(6000);
        player.tick(clock.now());
        assertEquals(Main.State.STOPPED, player.getState());  // Automatically stopped at the end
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

        player.setVolume(110);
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

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}