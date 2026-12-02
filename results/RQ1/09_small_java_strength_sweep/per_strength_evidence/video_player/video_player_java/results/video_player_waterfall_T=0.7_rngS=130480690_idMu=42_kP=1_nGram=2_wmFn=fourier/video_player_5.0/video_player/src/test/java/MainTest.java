import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerStateTransitions() {
        // Create a playlist and a player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Play should transition to PLAYING again
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop should transition to STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testTickProgression() {
        // Create a playlist and a player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Start playing and tick to advance position
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());

        // Tick beyond track duration should stop playback
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekAndNavigation() {
        // Create a playlist and a player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Seek to a position within the current track
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Seek beyond the current track's duration should clamp to the duration
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try moving to a non-existent next track
        assertFalse(player.next());
        assertFalse(player.next());

        // Try moving to a non-existent previous track
        assertFalse(player.previous());
        assertFalse(player.previous());
    }

    @Test
    void testVolumeControl() {
        // Create a playlist and a player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Default volume should be 100
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to a valid value
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume below 0 should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above 100 should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}