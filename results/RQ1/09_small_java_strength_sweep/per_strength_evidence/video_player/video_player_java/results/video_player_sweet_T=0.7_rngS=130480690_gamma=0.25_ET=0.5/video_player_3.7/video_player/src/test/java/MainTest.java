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
        // Seek within the valid duration of the first track
        player.seek(750);
        assertEquals(750, player.getPositionMs());

        // Seek to position beyond the track duration, which should clamp to the maximum duration
        player.seek(2000);
        assertEquals(track1.getDurationMs(), player.getPositionMs());

        // Seek to a negative position, which should clamp to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testNextPreviousNavigation() {
        // Navigate to the next track and verify index and position
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to the previous track and verify index and position
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate past the last track, which should remain at the last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Navigate before the first track, which should remain at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        // Verify default volume is 50
        assertEquals(50, player.getVolume());

        // Set volume to 75 and verify
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Increase volume above max (100) and verify clamping
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Decrease volume below min (0) and verify clamping
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player and verify effective volume is 0
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute the player and verify effective volume is equal to set volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}