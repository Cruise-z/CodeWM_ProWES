import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and add tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player to progress
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000); // Position should not change while paused
        assertEquals(1500, player.getPositionMs());

        // Resume playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(2500, player.getPositionMs());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        // Seek to a position within the track
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek beyond the track duration should clamp to duration
        player.seek(5000);
        assertEquals(3000, player.getPositionMs());

        // Seek before the track start should clamp to 0
        player.seek(-1000);
        assertEquals(0L, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs()); // Position resets on track change
        assertEquals(Main.State.STOPPED, player.getState()); // State resets on track change

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move to the previous track when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Attempt to move to the next track when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Set volume within range
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Set volume above maximum should clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume below minimum should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}