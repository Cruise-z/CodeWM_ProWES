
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

        long position = player.seek(1500); // Outside duration bound
        assertEquals(1000, position); // Should clamp to track duration

        position = player.seek(-100); // Outside lower bound
        assertEquals(0, position); // Should clamp to lower bound

        position = player.seek(500); // Inside valid range
        assertEquals(500, position);
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after moving to next track

        assertFalse(player.next()); // Cannot move past last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after moving to previous track

        assertFalse(player.previous()); // Cannot move before first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150); // Outside upper bound
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Outside lower bound
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume should be zero when muted

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume resets to actual volume post-unmute
    }
}