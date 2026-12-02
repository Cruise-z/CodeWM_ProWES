
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist with media tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Initialize player with the playlist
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
    public void testTickDrivenProgression() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Reset to start after track ends
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        long newPosition = player.seek(1500);
        assertEquals(1000, newPosition); // Clamped to track duration

        newPosition = player.seek(-100);
        assertEquals(0, newPosition); // Clamped to start position

        newPosition = player.seek(500);
        assertEquals(500, newPosition); // Valid position within track duration
    }

    @Test
    public void testNavigationBounds() {
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Cannot go previous from first track
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next()); // Move to second track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Cannot go next beyond last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Move back to first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume

        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Clamped to max volume

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to min volume

        player.setVolume(75);
        assertEquals(75, player.getVolume()); // Valid volume level

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume is zero when muted

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume()); // Restored to actual volume when unmuted
    }
}