import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {
    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Second Track", 2000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Initial state check
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertNull(player.getCurrentTrack());

        // Start playing and check the state
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        // Tick some time and check the state
        player.tick(500);
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(500, player.getPositionMs());

        // Tick to the end of the first track
        player.tick(600);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertNotNull(player.getCurrentTrack());
        assertEquals(track2, player.getCurrentTrack()); // Auto-moved to the next track after reaching the end
        assertEquals(0, player.getPositionMs()); // Position reset at new track

        // Stop the playback manually
        player.stop();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertNull(player.getCurrentTrack()); // No current track after stopping at the beginning
        assertEquals(0, player.getPositionMs()); // Position reset
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Second Track", 2000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Seek before playing should keep position at 0
        player.seek(500);
        assertEquals(0, player.getPositionMs());

        // Start playing and check the state
        player.play();
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        // Seek inside current track duration bounds
        player.seek(750);
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(750, player.getPositionMs());

        // Seek outside current track duration bounds should clamp to duration
        player.seek(1500);
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(1000, player.getPositionMs()); // Clamps to duration of current track

        // Move to the next track automatically after reaching the end
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs()); // Position reset at new track

        // Move to the next track when already at last track should stop
        assertFalse(player.next());
        assertNull(player.getCurrentTrack()); // No current track after reaching the end of the playlist
        assertEquals(0, player.getPositionMs()); // Position reset

        // Move to the previous track when already at first track should stop
        assertFalse(player.previous());
        assertNull(player.getCurrentTrack()); // No current track after reaching the start of the playlist
        assertEquals(0, player.getPositionMs()); // Position reset

        // Move to the first track after stopping at the start of the playlist
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs()); // Position reset at new track

        // Move to the next track after reaching the first track
        assertTrue(player.next());
        assertNotNull(player.getCurrentTrack());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs()); // Position reset at new track

        // Move directly to the second track using seek
        player.seek(1500); // This should move to the second track because 1500 > 1000
        assertNotNull(player.getCurrentTrack());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(500, player.getPositionMs()); // Position adjusted relative to second track duration
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        
        // Default volume check
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Volume up and check
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Volume up beyond upper bound and check
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Volume down and check
        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());

        // Volume down beyond lower bound and check
        player.setVolume(-25);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the volume and check
        player.mute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute the volume and check
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute with non-zero volume and check
        player.setVolume(75);
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        
        // Re-Mute the volume and check
        player.mute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
    
    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        // Since Main is expected to be headless and not to throw any exceptions,
        // we just call it and expect it to pass without errors
        // No additional assertions needed as per protocol compliance checks
    }
}