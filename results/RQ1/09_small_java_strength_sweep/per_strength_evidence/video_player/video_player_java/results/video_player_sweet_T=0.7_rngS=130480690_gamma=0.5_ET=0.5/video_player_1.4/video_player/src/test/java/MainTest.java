import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts playback
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause stops playback
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Position remains the same after pause
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Resume play after pause
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop resets position and sets state to STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Seek within track bounds
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond track duration clamps to duration
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek before track start clamps to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getDurationMs());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getDurationMs());

        // Previous track out of bounds does nothing
        assertFalse(player.previous());

        // Next track out of bounds does nothing
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above max clamps to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume below min clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute sets effective volume to 0
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test ensures Main.main runs without exceptions and returns cleanly
        Main.main(new String[0]);
        // Since Main.main does not return anything or modify global state, we simply invoke it
        // and check for no exceptions thrown.
    }
}