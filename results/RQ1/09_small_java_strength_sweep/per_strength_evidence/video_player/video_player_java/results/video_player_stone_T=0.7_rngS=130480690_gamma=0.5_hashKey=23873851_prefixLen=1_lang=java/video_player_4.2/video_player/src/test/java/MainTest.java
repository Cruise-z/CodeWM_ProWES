import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Play
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs()); // Position doesn't change

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekClampBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("1", "Demo Track 1", 2000);
        playlist.add(track);
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek out of upper bounds
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs());

        // Seek out of lower bounds
        player.seek(-500);
        assertEquals(0L, player.getPositionMs());

        // Valid seek
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Initial track
        Main.MediaTrack currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals("Demo Track 1", currentTrack.getTitle());
        assertEquals(2000L, player.getDurationMs());

        // Next
        assertTrue(player.next());
        currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals("Demo Track 2", currentTrack.getTitle());
        assertEquals(3000L, player.getDurationMs());

        // Previous
        assertTrue(player.previous());
        currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals("Demo Track 1", currentTrack.getTitle());
        assertEquals(2000L, player.getDurationMs());

        // Previous at boundary
        assertFalse(player.previous());
        currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals("Demo Track 1", currentTrack.getTitle());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Initial volume
        assertEquals(50, player.getVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set Volume
        player.setVolume(25);
        assertEquals(25, player.getVolume());

        // Clamp Volume above 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Clamp Volume below 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Muted volume
        player.setVolume(50);
        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Change volume while muted
        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute to reflect volume
        player.unmute();
        assertEquals(25, player.getEffectiveVolume());

        // Mute again
        player.mute();
        assertEquals(25, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}