
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        // Initialize track objects
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        // Initialize playlist and add tracks
        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Initialize player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testMainEntryPoint() {
        // Call the main method and ensure it runs without exceptions
        Main.main(null);
    }

    @Test
    public void testPlaybackStateMachine() {
        // Verify initial state is STOPPED
        assertEquals(State.STOPPED, player.getState());

        // Test play transition
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Test tick progression
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(State.PLAYING, player.getState());

        // Advance till the end and check for automatic STOPPED state transition
        player.tick(600);
        assertEquals(State.STOPPED, player.getState());

        // Test pause and resume behavior
        player.play();
        player.pause();
        assertEquals(State.PAUSED, player.getState());

        // Position should remain unchanged in PAUSED state
        player.tick(500);
        assertEquals(1100, player.getPositionMs());
        assertEquals(State.PAUSED, player.getState());

        // Resume playing after pause
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Check end-to-end behavior
        player.tick(2000);
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        // Seek within the valid duration of the current track
        player.play();
        long seekPosition = player.seek(200);
        assertEquals(200, seekPosition);

        // Seek outside the valid duration of the current track, clamps to bounds
        long seekEndOfTrack = player.seek(2000);
        assertEquals(1000, seekEndOfTrack);

        // Seek negative position, clamps to bounds
        long seekNegative = player.seek(-100);
        assertEquals(0, seekNegative);

        // Navigate to the next track, check the state transition
        boolean nextSuccessful = player.next();
        assertTrue(nextSuccessful);
        assertEquals(State.STOPPED, player.getState());

        // Navigate back to the previous track, check the state transition
        boolean previousSuccessful = player.previous();
        assertTrue(previousSuccessful);
        assertEquals(State.STOPPED, player.getState());

        // Navigate past the last track, check for bounds and transition
        assertFalse(player.next());

        // Navigate past the first track, check for bounds and transition
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Check initial volume is clamped to bounds
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max, clamps to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Decrease volume below min, clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Check effective volume is 0 when muted
        player.setVolume(75);
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Check effective volume matches internal when unmuted
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}