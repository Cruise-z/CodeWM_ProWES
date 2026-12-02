import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[]{});
        // This is a basic check to ensure the demo entry point runs without errors.
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end-of-track
        assertEquals(3000, player.getPositionMs()); // Position clamped to duration
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        // Seek inside bounds
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek outside bounds (negative)
        player.seek(-1);
        assertEquals(0, player.getPositionMs());

        // Seek outside bounds (positive)
        player.seek(4000);
        assertEquals(3000, player.getPositionMs()); // Clamps to duration

        // Navigate to next track
        assertFalse(player.next());

        // Navigate to previous track
        assertFalse(player.previous());
        
        // No additional tracks, ensure position reset
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);
        playlist.add(track2);
        
        player.next();
        assertTrue(player.getCurrentTrack().getTitle().equals("Demo Track 2"));
        assertEquals(Main.State.STOPPED, player.getState()); // Navigation resets to stopped
        
        player.previous();
        assertTrue(player.getCurrentTrack().getTitle().equals("Demo Track 1"));    
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        // Volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Volume too low
        player.setVolume(-1);
        assertEquals(0, player.getVolume());
        
        // Volume too high
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        
        // Volume after muting
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        
        // Volume after unmuting
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }
}