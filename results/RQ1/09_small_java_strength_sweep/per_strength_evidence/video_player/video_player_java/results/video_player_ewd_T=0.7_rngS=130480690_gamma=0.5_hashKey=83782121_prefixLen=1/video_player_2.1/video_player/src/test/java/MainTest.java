import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Initialize a player with the sample playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initially, player state should be STOPPED
        assertEquals(State.STOPPED, player.getState());

        // Play the track and check state
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Pause the track and check state
        player.pause();
        assertEquals(State.PAUSED, player.getState());

        // Stop the track and check state
        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        // Start playing
        player.play();

        // Advance position by 2500ms and verify position
        player.tick(2500);
        assertEquals(2500, player.getPositionMs());

        // Advance position again by 1500ms and verify position (should be at the end of the track)
        player.tick(1500);
        assertEquals(5000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Reset position and try advancing beyond track duration
        player.stop();
        player.tick(6000); // Should remain at the end of the track since it's stopped
        assertEquals(5000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek to 1000ms and verify position
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());

        // Seek to beyond duration and verify position (should clamp to duration)
        player.seek(6000);
        assertEquals(5000, player.getPositionMs());

        // Navigate to the next track and verify state and position
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
        assertEquals("Song Two", player.getCurrentTrack().getTitle());

        // Navigate back to the previous track and verify state and position
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
        assertEquals("Song One", player.getCurrentTrack().getTitle());

        // Attempt to navigate beyond bounds
        assertFalse(player.previous()); // No previous track
        assertFalse(player.next()); // No next track
        assertFalse(player.next()); // Still no next track
    }

    @Test
    public void testVolumeAndMute() {
        // Set volume to 75 and verify
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute and verify effective volume
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and verify effective volume
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of bounds and verify clamping
        player.setVolume(120); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamps to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}