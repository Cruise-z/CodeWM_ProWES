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
    public void testPlayerPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickAdvanceAndStopAtEndOfTrack() {
        player.play();
        clock.advance(500);
        player.tick(clock.now());
        assertEquals(500L, player.getPositionMs());

        clock.advance(600);
        player.tick(clock.now());
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekWithinBoundsAndClampingAtEndOfTrack() {
        player.seek(750);
        assertEquals(750L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerNextTrackWithBoundsChecking() {
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.PAUSED, player.getState());
        assertFalse(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerPreviousTrackWithBoundsChecking() {
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeControlAndMute() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());
        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}