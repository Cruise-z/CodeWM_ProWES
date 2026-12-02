import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize a sample playlist
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        playlist.add(new Main.MediaTrack("t3", "Demo Track 3", 5000));

        // Initialize a player with the sample playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testMainDemo() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testPlaybackStateMachine() {
        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the clock to advance position
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance position beyond track duration to trigger end-of-track behavior
        player.tick(2000);
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek within the track duration
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek outside the track duration (greater than max)
        player.seek(4000);
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek outside the track duration (less than min)
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Pause while playing
        player.play();
        player.tick(1000);
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Resume playing after pause
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testPlaylistNavigation() {
        // Navigate to next track
        player.play();
        player.tick(2000);
        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate to previous track
        player.previous();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Navigate past playlist end
        player.next();
        player.next();
        assertFalse(player.next());

        // Navigate past playlist start
        assertFalse(player.previous());
    }

    @Test
    void testVolumeControl() {
        // Check initial volume
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Decrease volume below min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Still muted after setting volume 0
    }
}