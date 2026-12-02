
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
        assertEquals(1000, player.getPositionMs()); // Reached end of first track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        long position = player.seek(500);
        assertEquals(500, position);

        position = player.seek(-100);
        assertEquals(0, position);

        position = player.seek(2000);
        assertEquals(1000, position); // Clamped to track duration
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        assertFalse(player.previous()); // Cannot go previous from first track

        assertTrue(player.next()); // Move to second track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Cannot go next from last track

        assertTrue(player.previous()); // Move back to first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeAndMuteControl() {
        assertEquals(50, player.getVolume()); // Default volume

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Clamped to max volume

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to min volume

        player.setVolume(50);
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}