
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Playlist playlist;
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        // Initialize tracks with default values
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        // Create a sample playlist
        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state is STOPPED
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
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the player
        player.play();

        // Simulate time passing with ticks
        player.tick(200);
        assertEquals(200, player.getPositionMs());
        
        // Advance another 400ms
        player.tick(400);
        assertEquals(600, player.getPositionMs());
        
        // Advance past the end of the track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        // Seek within the valid range
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        
        // Seek beyond the end of the track
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());
        
        // Seek negative position
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        
        // Navigate past the last track
        assertFalse(player.next());
        
        // Navigate back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        
        // Navigate before the first track
        assertFalse(player.previous());
        
        // Check that the state is STOPPED when navigating between tracks
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within the valid range
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Increase volume above max (should clamp to 100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        // Decrease volume below min (should clamp to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Mute and check effective volume
        player.setVolume(75);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute and check effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // Call the main method and ensure it runs without exceptions
        Main.main(null);
        // Additional assertions can be added if there are any outputs to verify
    }

    // Nested static classes to match the provided design
    static class MediaTrack extends Main.MediaTrack {
        public MediaTrack(String id, String title, long durationMs) {
            super(id, title, durationMs);
        }
    }

    static class Playlist extends Main.Playlist {
        public Playlist() {
            super();
        }
    }

    static class Player extends Main.Player {
        public Player(Playlist pl) {
            super(pl);
        }
    }
}