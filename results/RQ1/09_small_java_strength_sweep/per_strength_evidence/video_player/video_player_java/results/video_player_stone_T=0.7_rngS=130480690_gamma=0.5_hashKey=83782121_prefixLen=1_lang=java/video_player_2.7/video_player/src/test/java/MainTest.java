import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Track One", 5000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Track Two", 7000);
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
        clock = new Main.DeterministicClock();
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
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        clock.advance(2000);
        player.tick(clock.now());
        assertEquals(2000, player.getPositionMs());
        clock.advance(3000);
        player.tick(clock.now());
        assertEquals(5000, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamp() {
        player.play();
        assertEquals(5000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.seek(3000);
        assertEquals(3000, player.getPositionMs());

        player.seek(6000);
        assertEquals(5000, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        player.next();
        player.stop();
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeMuteUnmute() {
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertEquals(100, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}