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

        // Initialize Playlist and add tracks
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        // Initialize Player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testMainEntryPoint() {
        // Call the main method and verify it runs without exceptions
        Main.main(new String[]{});
        // Additional assertions can be added here if needed
    }

    @Test
    void testPlaybackStateMachine() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and check state transition
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick the player by 600ms, which should reach the end of the track
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        // Seek to 500ms
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek outside the valid range
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        // Navigate to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        // Navigate out of bounds
        assertFalse(player.previous());
        assertFalse(player.next());
    }

    @Test
    void testVolumeControl() {
        // Set volume to 50
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume outside the valid range
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}