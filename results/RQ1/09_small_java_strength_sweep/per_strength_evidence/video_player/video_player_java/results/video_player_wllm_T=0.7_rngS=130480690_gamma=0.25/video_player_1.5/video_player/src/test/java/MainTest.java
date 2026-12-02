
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

        // Advance further to the end of the track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after reaching the end
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek to a position within the track
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond the duration of the track, should clamp to the end
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try to move previous when already at the first track, should fail
        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try to move next when already at the last track, should fail
        player.next();
        assertFalse(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 50
        assertEquals(50, player.getVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above max (100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below min (0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}