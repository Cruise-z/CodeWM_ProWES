import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 6000);
        Main.MediaTrack t3 = new Main.MediaTrack("t3", "Demo Track 3", 4000);

        Main.Playlist playlist = new Main.Playlist();
        playlist.add(t1);
        playlist.add(t2);
        playlist.add(t3);

        player = new Main.Player(playlist);
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlaybackStateMachine() {
        player.play();
        clock.advance(4000);
        player.tick(clock.now());
        assertEquals(4000, player.getPositionMs());

        clock.advance(2000);
        player.tick(clock.now());
        assertEquals(6000, player.getPositionMs());

        player.pause();
        clock.advance(4000);
        player.tick(clock.now());
        assertEquals(6000, player.getPositionMs());

        player.play();
        clock.advance(4000);
        player.tick(clock.now());
        assertEquals(4000, player.getPositionMs());

        clock.advance(6000);
        player.tick(clock.now());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(4000);
        assertEquals(4000, player.getPositionMs());

        boolean success = player.next();
        assertTrue(success);
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        success = player.seek(7500);
        assertEquals(6000, player.getPositionMs());

        success = player.previous();
        assertTrue(success);
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        success = player.previous();
        assertFalse(success);
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(101);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
    }
}