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
        MediaTrack track1 = new MediaTrack("1", "Song 1", 3000);
        MediaTrack track2 = new MediaTrack("2", "Song 2", 4000);
        playlist.add(track1);
        playlist.add(track2);

        // Initialize a player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Play the player
        player.play();
        assertEquals(State.PLAYING, player.getState());

        // Tick the player to advance time
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(State.PAUSED, player.getState());

        // Tick the player while paused
        player.tick(1000);
        assertEquals(1500, player.getPositionMs()); // Position should not change

        // Stop the player
        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position should reset to 0
    }

    @Test
    public void testSeekAndNavigation() {
        // Play the player
        player.play();

        // Seek past the end of the track
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Clamped to duration
        assertEquals(State.STOPPED, player.getState()); // Should stop after reaching end of track

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position should reset to 0

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position should reset to 0

        // Try to move previous when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Try to move next when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Set volume to 50
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 150 (out of bounds)
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume to -10 (out of bounds)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }

    @Test
    public void testMainEntry() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }
}