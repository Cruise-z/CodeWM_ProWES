import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a playlist and add tracks
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Demo Track 1", 5000);
        MediaTrack track2 = new MediaTrack("2", "Demo Track 2", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Initialize a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testMain() {
        // Run the main method to ensure it runs without errors
        Main.main(new String[0]);
    }

    @Test
    public void testPlaybackStateMachine() {
        // Initial state should be STOPPED
        assertEquals(State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Tick should advance position
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(State.PAUSED, player.getState());

        // Tick should not advance position while paused
        player.tick(1000);
        assertEquals(2000, player.getPositionMs());

        // Resume should transition back to PLAYING
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Tick should advance position again
        player.tick(3000);
        assertEquals(5000, player.getPositionMs());

        // Stop should transition to STOPPED and reset position
        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Play should transition to PLAYING from STOPPED
        player.play();
        assertEquals(State.PLAYING, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        // Play the first track
        player.play();

        // Seek to a specific position within the first track
        player.seek(4000);
        assertEquals(4000, player.getPositionMs());

        // Tick should advance position from seek position
        player.tick(2000);
        assertEquals(5000, player.getPositionMs()); // Reached end of first track

        // Next should transition to the second track and reset position
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(7000, player.getDurationMs());

        // Previous should transition back to the first track and reset position
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(5000, player.getDurationMs());

        // Trying to go previous from the first track should fail
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Trying to go next from the last track should fail
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Default volume should be 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Setting volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Muting should set effective volume to 0
        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmuting should restore effective volume
        player.unmute();
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Setting volume below bounds should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Setting volume above bounds should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}