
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
        // Initialize MediaTracks
        track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000);

        // Initialize Playlist and add MediaTracks
        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Initialize Player with the Playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state is STOPPED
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
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickDrivenProgression() {
        // Play the player
        player.play();

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance another 600ms, which should reach the end of the track
        player.tick(600);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex()); // Should remain at the first track
    }

    @Test
    public void testSeekBoundsClamping() {
        // Seek within the valid range
        long seekPosition = player.seek(500);
        assertEquals(500, seekPosition);

        // Seek past the end of the track
        seekPosition = player.seek(2000);
        assertEquals(track1.getDurationMs(), seekPosition);

        // Seek before the start of the track
        seekPosition = player.seek(-100);
        assertEquals(0, seekPosition);
    }

    @Test
    public void testNavigationBounds() {
        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        // Attempt to move to the next track when already at the last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        // Attempt to move to the previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMuteControl() {
        // Default volume is 50
        assertEquals(50, player.getVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above max (100)
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below min (0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume after unmuting
        player.setVolume(60);
        assertFalse(player.isMuted());
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());
    }
}