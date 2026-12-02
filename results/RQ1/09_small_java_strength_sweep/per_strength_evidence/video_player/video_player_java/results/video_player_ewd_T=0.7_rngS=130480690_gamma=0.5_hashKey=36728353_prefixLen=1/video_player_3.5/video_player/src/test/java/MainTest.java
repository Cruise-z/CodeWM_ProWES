import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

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
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.tick(500L); // Reach the end of the current track
        assertEquals(1000L, player.getPositionMs());
        assertTrue(player.isStoppedOrPaused());
        assertEquals(1000L, player.getDurationMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.tick(100L); // No effect after reaching the end of the current track
        assertTrue(player.isStoppedOrPaused());
        assertEquals(1000L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.tick(300L); // Current position is at 300ms

        player.seek(-100L); // Seek to an invalid negative position, clamping to 0
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.isStoppedOrPaused());

        player.tick(400L); // Move forward 400ms, position is at 400ms

        player.seek(2000L); // Seek to an invalid large position, clamping to track duration (1000ms)
        assertTrue(player.isStoppedOrPaused());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next()); // Move to track 2
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.isStoppedOrPaused());

        assertFalse(player.next()); // No next track, stay at the last track and stop
        assertTrue(player.isStoppedOrPaused());
        assertEquals(2000L, player.getDurationMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        assertTrue(player.previous()); // Move to track 1
        assertTrue(player.isStoppedOrPaused());
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        assertFalse(player.previous()); // No previous track, stay at the first track and stop
        assertTrue(player.isStoppedOrPaused());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-20);
        assertEquals(0, player.getVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());

        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    private boolean isStoppedOrPaused() {
        return player.getState() == Main.State.STOPPED || player.getState() == Main.State.PAUSED;
    }
}