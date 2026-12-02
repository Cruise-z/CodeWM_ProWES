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
        assertEquals(Main.Player.State.STOPPED, player.getState());

        // Play track 1
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        // Tick to progress
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());
        
        // Reach end of track 1
        player.tick(1500);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs()); // Position should clamp to duration
        
        // Auto stop after end of track 1
        player.next();
        assertEquals(Main.Player.State.STOPPED, player.getState()); // Should not auto-play next track when stopped
        assertEquals(1, player.getCurrentIndex());
        
        // Start track 2
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        // Seek
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());
        
        // Pause
        player.pause();
        assertEquals(Main.Player.State.PAUSED, player.getState());

        // Resume from pause
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        // Stop
        player.stop();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position should reset
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Seek bounds clamping
        player.seek(-1000);
        assertEquals(0, player.getPositionMs()); // Clamps to start

        player.seek(15000);
        assertEquals(3000, player.getPositionMs()); // Clamps to duration of current track

        // Navigation
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets

        // Navigate to invalid index
        assertFalse(player.previous()); // Can't navigate before first track

        for (int i = 0; i <= playlist.size(); i++) {
            player.next();
        }
        assertFalse(player.next()); // Can't navigate past last track

        // Current track after reaching end
        assertNull(player.getCurrentTrack()); // No current track after reaching end
        assertEquals(Main.Player.State.STOPPED, player.getState()); // Should stop after reaching end
        assertEquals(0, player.getPositionMs()); // Position should reset
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        
        Main.Player player = new Main.Player(playlist);
        
        // Volume bounds clamping
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        player.setVolume(-1);
        assertEquals(0, player.getVolume());
        
        // Volume control
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Mute/Unmute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        
        // Setting volume while muted
        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}