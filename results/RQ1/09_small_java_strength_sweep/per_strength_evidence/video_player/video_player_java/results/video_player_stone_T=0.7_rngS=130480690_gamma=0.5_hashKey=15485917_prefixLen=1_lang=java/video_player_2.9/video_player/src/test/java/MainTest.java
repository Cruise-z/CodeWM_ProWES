import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[]{});
        // This is a basic check to ensure the main function runs without errors
        // Since there are no assertions here, we rely on the fact that the program completes successfully
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Initial state
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the first track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick halfway through track 1
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());
        
        // Tick to the end of track 1
        player.tick(1500);
        assertEquals(0, player.getPositionMs()); // Position resets to 0
        assertEquals(Main.State.STOPPED, player.getState()); // Automatically stops at end of track

        // Start the second track
        player.next();
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick past the duration of the second track
        player.tick(6000);
        assertEquals(0, player.getPositionMs()); // Position resets to 0
        assertEquals(Main.State.STOPPED, player.getState()); // Automatically stops at end of track
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Seek within bounds
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek beyond upper bound
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Clamps to duration

        // Seek below lower bound
        player.seek(-1);
        assertEquals(0, player.getPositionMs()); // Clamps to 0

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets to 0
        assertEquals(Main.State.STOPPED, player.getState()); // State resets to stopped

        // Navigate to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets to 0
        assertEquals(Main.State.STOPPED, player.getState()); // State resets to stopped
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        
        Main.Player player = new Main.Player(playlist);
        
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Set volume above upper bound
        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Clamps to 100

        // Set volume below lower bound
        player.setVolume(-1);
        assertEquals(0, player.getVolume()); // Clamps to 0

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume is 0 when muted

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume()); // Effective volume returns to set volume
    }
}