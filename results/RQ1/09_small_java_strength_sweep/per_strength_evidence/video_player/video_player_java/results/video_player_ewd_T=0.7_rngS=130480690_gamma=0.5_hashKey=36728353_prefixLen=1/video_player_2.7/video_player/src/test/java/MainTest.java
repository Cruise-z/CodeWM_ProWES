import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class MainTest {

    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(600);
        assertEquals(0L, player.getPositionMs()); // Should auto-stop after reaching duration
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testSeekClamping() {
        player.seek(-100L); // Below 0
        assertEquals(0L, player.getPositionMs());
        player.seek(3000L); // Above duration
        assertEquals(1000L, player.getPositionMs()); // Duration of first track
    }

    @Test
    public void testNavigationBounds() {
        player.next();
        assertTrue(player.next()); // Move to track 2
        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous()); // Move to track 1
        assertFalse(player.previous()); // No previous track
        assertEquals(0, player.getCurrentIndex());
        player.stop();
        assertTrue(player.next()); // Move to track 2 and stop
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.previous()); // Move to track 1 and stop
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(200); // Above 100
        assertEquals(100, player.getVolume());
        player.setVolume(-1); // Below 0
        assertEquals(0, player.getVolume());
    }
}