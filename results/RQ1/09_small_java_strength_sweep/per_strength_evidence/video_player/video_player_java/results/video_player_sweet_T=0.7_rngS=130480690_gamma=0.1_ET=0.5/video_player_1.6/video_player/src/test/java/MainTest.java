
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the track
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the track
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the track
        player.play();

        // Simulate time passing
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Simulate time passing beyond track duration
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs()); // Position clamped to track duration
    }

    @Test
    public void testPlayerSeekNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within the track bounds
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Seek out of the track bounds should clamp to track duration
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move previous from first track should fail
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());

        // Attempt to move next from last track should fail
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1500L, player.getDurationMs());
    }

    @Test
    public void testPlayerVolumeMute() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of bounds should clamp to [0, 100]
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // Call the main entry point
        Main.main(new String[0]);

        // This test ensures that Main.main runs without errors and returns cleanly
        // Additional assertions can be added here if needed to verify specific behavior
    }
}