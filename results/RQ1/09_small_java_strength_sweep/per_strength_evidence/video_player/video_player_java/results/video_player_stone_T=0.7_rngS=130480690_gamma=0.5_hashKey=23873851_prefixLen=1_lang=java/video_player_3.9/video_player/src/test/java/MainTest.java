import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize Playlist with sample MediaTracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("2", "Demo Track 2", 3000));

        // Initialize Player with Playlist
        player = new Main.Player(playlist);

        // Initialize Deterministic Clock
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayerStateTransitions() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick to move the playback position
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Play again
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop
        player.stop();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampBoundsAndEndStopBehavior() {
        // Start playing the first track
        player.play();

        // Seek past the end of the track
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick to move beyond the track's duration
        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNextPreviousNavigationWithBoundsReset() {
        // Start playing the first track
        player.play();

        // Move to the next track
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try moving forward when already on last track
        assertFalse(player.next());

        // Move to previous track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try moving backward when already on first track
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeClampMuteUnmuteEffectiveVolume() {
        // Check default volume
        assertEquals(50, player.getVolume());

        // Increase volume beyond the max limit
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Decrease volume beyond the min limit
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and verify effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Assuming the original volume was 50
    }

    @Test
    public void testMainMainRunsCleanlyWithoutErrors() {
        // This is a smoke test for the main method
        Main.main(new String[0]); // No assertions needed as we assume no exceptions are thrown
    }
}