import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerBasicOperations() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());

        // Play track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player by 500 ms
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to 1500 ms
        player.seek(1500L);
        assertEquals(1500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to 2500 ms (beyond current track duration)
        player.seek(2500L);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(3000L, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());

        // Previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());

        // Pause track
        player.play();
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop track
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testBoundaryConditions() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Seek to negative position
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Seek to position beyond track duration
        player.seek(2500L);
        assertEquals(2000L, player.getPositionMs());

        // Move to next track when last track is playing
        assertFalse(player.next());

        // Move to previous track when first track is playing
        assertFalse(player.previous());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Check default volume and mute status
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());

        // Mute player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume below minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above maximum
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute player again and check effective volume
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}