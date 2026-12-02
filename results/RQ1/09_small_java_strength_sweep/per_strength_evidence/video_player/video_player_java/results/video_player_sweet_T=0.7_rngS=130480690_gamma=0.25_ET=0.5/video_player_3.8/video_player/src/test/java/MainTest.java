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

        // Seek to position beyond the track duration (should clamp to track duration)
        player.seek(2000);
        assertEquals(track1.getDurationMs(), player.getPositionMs());

        // Seek to negative position (should clamp to 0)
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testNextPreviousTrackNavigation() {
        // Navigate to the next track from the first track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());

        // Navigate back to the previous track from the second track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());

        // Trying to navigate beyond the start or end of the playlist should fail without changing state
        assertFalse(player.previous());
        assertFalse(player.next());
    }

    @Test
    void testVolumeControlMuteUnmute() {
        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player, effective volume should be 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume should match set volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume to 120 (should clamp to 100)
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to -10 (should clamp to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}