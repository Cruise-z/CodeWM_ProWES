import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Initialize the player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testMainMethod() {
        // This test checks that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testPlayPauseStop() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testTick() {
        player.play();

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance another 600ms, should reach end of track and stop
        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // duration of the first track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeek() {
        player.play();

        // Seek to 500ms
        long newPosition = player.seek(500);
        assertEquals(500, newPosition);
        assertEquals(500, player.getPositionMs());

        // Seek beyond track duration, should clamp to 1000ms
        newPosition = player.seek(2000);
        assertEquals(1000, newPosition);
        assertEquals(1000, player.getPositionMs());

        // Seek to negative position, should clamp to 0ms
        newPosition = player.seek(-100);
        assertEquals(0, newPosition);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testNextPrevious() {
        player.play();

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try to move previous from first track, should fail
        assertFalse(player.previous());

        // Try to move next from last track, should fail
        player.next();
        assertFalse(player.next());
    }

    @Test
    void testVolumeControl() {
        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player, effective volume should be 0
        player.mute();
        assertEquals(75, player.getVolume());
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume should be 75
        player.unmute();
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above max (100)
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below min (0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}