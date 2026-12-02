import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize MediaTracks
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);

        // Create and populate Playlist
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Initialize Player
        player = new Main.Player(playlist);
    }

    @Test
    void testMainMethodDeterministicRun() {
        // This test ensures that Main.main runs without side effects and completes successfully.
        Main.main(new String[0]);
    }

    @Test
    void testPlaybackStateMachine() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and check state transition
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player by 500ms and check position
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance position beyond track duration and check state transition to STOPPED
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        // Seek within the bounds of the track
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond the upper bound of the track
        player.seek(2000);
        assertEquals(1000, player.getPositionMs()); // Clamps to track duration

        // Seek below the lower bound of the track
        player.seek(-100);
        assertEquals(0, player.getPositionMs()); // Clamps to 0

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to the previous track
        assertTrue(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to navigate beyond the start of the playlist
        assertFalse(player.previous());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to navigate beyond the end of the playlist
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControl() {
        // Check initial volume settings
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume above max and check clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below min and check clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume to 50 and check setting is applied correctly
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute player and check effective volume is 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player and check effective volume matches actual volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}