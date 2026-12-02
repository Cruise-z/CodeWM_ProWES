import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000L);
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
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
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        player.tick(600L); // should stop at duration
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.seek(-100L); // should clamp to 0
        assertEquals(0L, player.getPositionMs());
        player.seek(1500L); // should clamp to duration
        assertEquals(1000L, player.getPositionMs());
        player.next();
        player.seek(2500L); // should clamp to new duration
        assertEquals(2000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous()); // cannot go previous
        assertTrue(player.next()); // can go to track 2
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // cannot go beyond last track
        assertTrue(player.previous()); // can go back to track 1
        assertEquals(0, player.getCurrentIndex());
        player.stop();
        assertTrue(player.next()); // moving to track 2 should reset position and state
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(120); // should clamp to 100
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // should clamp to 0
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // still 0 even if volume set to 0
        player.setVolume(75);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]); // Ensure main does not throw exceptions and returns cleanly
    }
}