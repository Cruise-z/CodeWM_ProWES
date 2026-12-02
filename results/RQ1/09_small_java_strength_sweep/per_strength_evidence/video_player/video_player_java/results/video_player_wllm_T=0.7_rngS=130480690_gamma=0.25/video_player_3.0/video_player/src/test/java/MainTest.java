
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
    public void testPlayerStateMachine() {
        // Initial state check
        assertEquals(State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Advance time
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Automatic stop when reaching end of track
        player.tick(600);
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        // Seek within track bounds
        player.play();
        long seekPosition = player.seek(200);
        assertEquals(200, seekPosition);

        // Seek beyond track duration
        seekPosition = player.seek(2000);
        assertEquals(1000, seekPosition);

        // Seek negative position
        seekPosition = player.seek(-100);
        assertEquals(0, seekPosition);
    }

    @Test
    public void testNavigationBounds() {
        // Navigate to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(State.STOPPED, player.getState());

        // Navigate to next track when already at the last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Navigate to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(State.STOPPED, player.getState());

        // Navigate to previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Set default volume
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrease volume below min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}