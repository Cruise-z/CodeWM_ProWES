import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));

        // Initialize Player with the above playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testMainEntryPoint() {
        // Call the main method and observe its behavior
        Main.main(new String[]{});
        // No assertions needed here, we primarily care that the main method runs without exceptions
    }

    @Test
    void testPlayPauseStop() {
        // Verify initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play from STOPPED state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause from PLAYING state
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop from PAUSED state
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testTick() {
        player.play();

        // Advance 2 seconds
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Advance 2.5 seconds more, past track 1's duration (4000ms)
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex()); // Should switch to track 2
    }

    @Test
    void testSeekBounds() {
        // Seek within the valid duration of the first track (<=4000ms)
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek outside the valid duration of the first track (>4000ms), clamps to track duration
        player.seek(5000);
        assertEquals(4000, player.getPositionMs());
    }

    @Test
    void testNextPreviousTrackNavigation() {
        // Navigate to the next track from track 1 to track 2
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to the previous track from track 2 to track 1
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot navigate backward further than track 1
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Cannot navigate forward beyond the last track
        assertFalse(player.next());
        assertFalse(player.next());
        assertEquals(2, player.getCurrentIndex());
    }

    @Test
    void testVolumeControls() {
        // Check volume is initially set to 100 and effective volume matches
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to 50 and verify both properties change accordingly
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute player, effective volume drops to 0 while volume remains unchanged
        player.mute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume matches the previously set volume value
        player.unmute();
        assertTrue(player.isMuted());
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
    }
}