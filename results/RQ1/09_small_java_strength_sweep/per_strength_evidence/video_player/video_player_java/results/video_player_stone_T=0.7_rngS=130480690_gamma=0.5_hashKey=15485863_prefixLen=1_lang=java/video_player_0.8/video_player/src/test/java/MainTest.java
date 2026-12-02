import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance the position
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Pause the track
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000); // Position should not change while paused
        assertEquals(1500, player.getPositionMs());

        // Resume playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance the position again
        player.tick(500);
        assertEquals(2000, player.getPositionMs());

        // Stop the track
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position should reset to 0
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within the first track
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek beyond the duration of the first track should clamp to the duration
        player.seek(4000);
        assertEquals(3000, player.getPositionMs());

        // Seek to negative time should clamp to 0
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(4000, player.getDurationMs());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getDurationMs());

        // Attempt to move previous when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());

        // Attempt to move next when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50
        assertEquals(50, player.getVolume());

        // Set volume within valid range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above maximum should clamp to 100
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Set volume below minimum should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was previously set to 0
    }

    @Test
    public void testMainEntryPoint() {
        // Simply call Main.main to ensure it runs deterministically without side effects
        Main.main(new String[]{});
    }
}