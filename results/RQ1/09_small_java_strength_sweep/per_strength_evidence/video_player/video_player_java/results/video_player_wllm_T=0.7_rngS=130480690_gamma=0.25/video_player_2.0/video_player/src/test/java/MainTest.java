
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Initialize a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initially, player should be in STOPPED state
        assertEquals(Main.State.STOPPED, player.getState());

        // After play, player should be in PLAYING state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // After pause, player should be in PAUSED state
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // After stop, player should be in STOPPED state
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTick() {
        // Play the player
        player.play();

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance another 600ms, should reach end of track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeek() {
        // Seek to 500ms
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek to 1500ms, should clamp to 1000ms (duration of first track)
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testNextPrevious() {
        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try to move previous when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Try to move next when already at the last track
        player.next();
        player.next(); // Move to the last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume above max (150), should clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume below min (-20), should clamp to 0
        player.setVolume(-20);
        assertEquals(0, player.getVolume());
    }
}