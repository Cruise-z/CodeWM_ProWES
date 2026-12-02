
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    void setUp() {
        // Initialize the playlist with some tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1500));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2500));
        
        // Initialize the player with the playlist
        player = new Main.Player(playlist);
        
        // Initialize the clock (although it's not directly used by player, we initialize it for potential future use)
        clock = new Main.DeterministicClock();
    }

    @Test
    void testPlayPauseStop() {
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
    void testTickDrivenProgression() {
        // Start playing
        player.play();

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance another 600ms, should reach the end of the first track
        player.tick(600);
        assertEquals(1500, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Position should remain at the end of the track after advancing further
        player.tick(200);
        assertEquals(1500, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekBounds() {
        // Seek within the valid range
        long seekPosition = player.seek(750);
        assertEquals(750, seekPosition);

        // Seek beyond the end of the track, should clamp to duration
        seekPosition = player.seek(2000);
        long trackDuration = player.getDurationMs();
        assertEquals(trackDuration, seekPosition);

        // Seek negative position, should clamp to 0
        seekPosition = player.seek(-100);
        assertEquals(0, seekPosition);
    }

    @Test
    void testNavigationBounds() {
        // Navigate to the next track
        boolean success = player.next();
        assertTrue(success);
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to the previous track
        success = player.previous();
        assertTrue(success);
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try going previous when already at the start
        success = player.previous();
        assertFalse(success);
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to the last track
        for (int i = 0; i < playlist.size() - 1; i++) {
            player.next();
        }
        assertEquals(playlist.size() - 1, player.getCurrentIndex());

        // Try going next when already at the end
        success = player.next();
        assertFalse(success);
        assertEquals(playlist.size() - 1, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        // Set volume within the valid range
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Volume should remain within the valid range after exceeding upper bound
        player.setVolume(200);
        assertEquals(100, player.getVolume());

        // Volume should remain within the valid range after exceeding lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Check effective volume when muted
        player.setVolume(75);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Check effective volume when unmuted
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}