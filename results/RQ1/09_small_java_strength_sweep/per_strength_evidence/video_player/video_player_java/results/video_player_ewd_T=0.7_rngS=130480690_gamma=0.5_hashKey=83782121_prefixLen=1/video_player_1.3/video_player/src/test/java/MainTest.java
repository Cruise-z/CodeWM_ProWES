import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("track1", "Song One", 30000); // 30 seconds
        track2 = new Main.MediaTrack("track2", "Song Two", 45000); // 45 seconds
        playlist.add(track1);
        playlist.add(track2);

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initially player is stopped
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        // Play the player
        player.play();

        // Tick 10 seconds
        player.tick(10000);
        assertEquals(10000, player.getPositionMs());

        // Tick another 10 seconds, should not exceed track duration
        player.tick(10000);
        assertEquals(20000, player.getPositionMs());

        // Tick enough to reach the end of the track
        player.tick(15000);
        assertEquals(30000, player.getPositionMs()); // Should clamp to track duration
        assertEquals(Main.State.STOPPED, player.getState()); // Should auto-stop at end of track
    }

    @Test
    public void testSeekNavigation() {
        // Seek within bounds
        player.seek(15000);
        assertEquals(15000, player.getPositionMs());

        // Seek past bounds should clamp to track duration
        player.seek(50000);
        assertEquals(30000, player.getPositionMs());

        // Navigate to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Attempt to navigate beyond last track should stop player
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to navigate before first track should stop player
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume below bounds should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above bounds should clamp to 100
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Mute and unmute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}