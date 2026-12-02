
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

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop at the end of the track
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();

        long position = player.seek(1500); // Seek outside the track duration
        assertEquals(1000, position); // Should clamp to track duration

        position = player.seek(-100); // Seek outside the start of the track
        assertEquals(0, position); // Should clamp to start of the track

        position = player.seek(500); // Seek within the track duration
        assertEquals(500, position); // Should remain at the desired position
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Cannot go previous when at the first track
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next()); // Move to the next track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Cannot go next when at the last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Move back to the first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume

        player.setVolume(150); // Set volume above maximum
        assertEquals(100, player.getVolume()); // Should clamp to maximum

        player.setVolume(-10); // Set volume below minimum
        assertEquals(0, player.getVolume()); // Should clamp to minimum

        player.setVolume(75); // Set volume within valid range
        assertEquals(75, player.getVolume()); // Should remain at the desired volume

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume should be 0 when muted

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume()); // Effective volume should match set volume when not muted
    }
}