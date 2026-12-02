import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[]{});
        // This is a basic check to ensure the main method runs without errors
        // Since there are no side effects, we don't need to assert anything specific here
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Start playing the first track
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());
        
        // Tick to progress the playback by 1500ms
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());
        
        // Pause playback
        player.pause();
        assertEquals(Main.Player.State.PAUSED, player.getState());
        
        // Resume playback (should remain in paused state)
        player.play();
        assertEquals(Main.Player.State.PAUSED, player.getState());

        // Stop playback
        player.stop();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Start playing the first track
        player.play();

        // Seek to a position within the track duration
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek to a position beyond the track duration (should clamp to duration)
        player.seek(4000);
        assertEquals(3000, player.getPositionMs()); // Clamped to the duration of the first track

        // Seek to a negative position (should clamp to 0)
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position should reset
        assertEquals(track2.getDurationMs(), player.getDurationMs()); // Duration should match the second track

        // Move to the next track again (should stop and return false as no next track exists)
        assertFalse(player.next());
        assertEquals(Main.Player.State.STOPPED, player.getState());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position should reset

        // Move to the previous track again (should stop and return false as no previous track exists)
        assertFalse(player.previous());
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        
        // Check initial volume
        assertEquals(50, player.getVolume());
        
        // Set volume to a valid level
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Set volume above maximum (should clamp to 100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        // Set volume below minimum (should clamp to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0, so effective volume is 0
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
    }
}