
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
        // Initialize tracks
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
    public void testPlayPauseStop() {
        // Initial state check
        assertEquals(State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the player
        player.play();

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());
        assertEquals(State.PLAYING, player.getState());

        // Advance another 600ms, which should auto-stop at the end
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Position reset check after stopping
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekBoundsClamping() {
        // Seek within the valid range
        long seekPosition = player.seek(500);
        assertEquals(500, seekPosition);

        // Seek past the end of the track, clamps to duration
        long seekEndOfTrack = player.seek(2000);
        assertEquals(track1.getDurationMs(), seekEndOfTrack);

        // Seek negative position, clamps to 0
        long seekNegative = player.seek(-100);
        assertEquals(0, seekNegative);
    }

    @Test
    public void testNextPreviousNavigation() {
        // Navigate to the next track
        boolean nextSuccessful = player.next();
        assertTrue(nextSuccessful);
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Navigate back to the previous track
        boolean previousSuccessful = player.previous();
        assertTrue(previousSuccessful);
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        // Attempt to navigate beyond the start of the playlist
        assertFalse(player.previous());

        // Navigate back to the next track again
        nextSuccessful = player.next();
        assertTrue(nextSuccessful);

        // Attempt to navigate beyond the end of the playlist
        assertFalse(player.next());
    }

    @Test
    public void testVolumeAndMuteControl() {
        // Set volume within the valid range
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above the maximum value, clamps to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below the minimum value, clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player, effective volume becomes 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume reverts to last set volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set non-zero volume and mute/unmute to ensure effective volume updates correctly
        player.setVolume(75);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}