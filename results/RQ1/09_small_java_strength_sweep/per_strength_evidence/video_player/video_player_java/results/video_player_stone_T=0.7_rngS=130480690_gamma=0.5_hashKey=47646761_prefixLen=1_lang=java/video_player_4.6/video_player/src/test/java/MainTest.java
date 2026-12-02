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
        playlist.add(new Main.MediaTrack("t1", "Demo 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo 2", 2000));
        playlist.add(new Main.MediaTrack("t3", "Demo 3", 1500));

        player = new Main.Player(playlist);
        clock.advance(0);
        player.tick(0);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        clock.advance(500);
        player.tick(clock.now());
        assertEquals(500, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        clock.advance(400);
        player.tick(clock.now());
        assertEquals(500, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndClamping() {
        assertEquals(0, player.getPositionMs());

        long seekTo = 500;
        assertEquals(seekTo, player.seek(seekTo));

        seekTo = 1200;
        assertEquals(seekTo, player.seek(seekTo));

        seekTo = 5000;  // Beyond track 1 duration
        assertEquals(player.getDurationMs(), player.seek(seekTo));

        seekTo = -100;  // Below valid position
        assertEquals(0, player.seek(seekTo));

        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNavigationNextPrevious() {
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());  // Because initially player is STOPPED, not muted

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());  // Because initially player is STOPPED, not muted

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());  // Because initially player is STOPPED, not muted

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());  // Because initially player is STOPPED, not muted

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());  // Because initially player is STOPPED, not muted

        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());  // Now muted

        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());  // Now unmuted
    }
}