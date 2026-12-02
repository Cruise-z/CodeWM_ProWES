
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Initialize a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initially, player should be in STOPPED state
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
    public void testTickProgression() {
        // Start playing
        player.play();

        // Simulate time passing
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Simulate time passing to end of track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after track ends
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek out of bounds should clamp to track duration
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position should reset
        assertEquals(Main.State.STOPPED, player.getState()); // State should be STOPPED

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position should reset
        assertEquals(Main.State.STOPPED, player.getState()); // State should be STOPPED

        // Attempt to move previous from first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Attempt to move next from last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of bounds should clamp to [0, 100]
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-50);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Still muted, effective volume is 0

        // Mute again and unmute
        player.mute();
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}