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
        // Call the main method and verify that the player state is STOPPED initially
        Main.main(new String[0]);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayPauseStop() {
        // Verify initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player and verify state is PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player and verify state is PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the player and verify state is STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testTickDrivenProgression() {
        // Start playing the player
        player.play();

        // Advance 500ms and verify position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance another 600ms reaching the end of the track, which should automatically stop the player
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekBounds() {
        // Start playing the player
        player.play();

        // Seek within the valid duration of the track and verify position
        long seekPosition = 750;
        player.seek(seekPosition);
        assertEquals(seekPosition, player.getPositionMs());

        // Seek beyond the valid duration of the track, which should clamp to the maximum duration
        long invalidSeekPosition = 2000;
        player.seek(invalidSeekPosition);
        assertEquals(track1.getDurationMs(), player.getPositionMs());

        // Seek negative position, which should clamp to 0
        long negativeSeekPosition = -100;
        player.seek(negativeSeekPosition);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testNavigationBounds() {
        // Verify initial current index is 0
        assertEquals(0, player.getCurrentIndex());

        // Navigate to the next track and verify current index and position reset
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate to the next track again (which should go out of bounds and return false)
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex()); // Current index does not change on failed navigation

        // Navigate back to the previous track and verify current index and position reset
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate back to the previous track again (which should go out of bounds and return false)
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex()); // Current index does not change on failed navigation
    }

    @Test
    void testVolumeControl() {
        // Verify default volume is 50 and effective volume is equal to default volume initially
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75 and verify both volume and effective volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player and verify effective volume is 0 while volume remains 75
        player.mute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player and verify both volume and effective volume reset
        player.unmute();
        assertTrue(player.isMuted());
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
    }
}