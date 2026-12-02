import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Play the player, check state and position
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());

        // Advance time, check position
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());
        
        // Advance beyond track duration, check position and state
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Seek to middle of first track
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Seek beyond first track duration, clamp to end of first track
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Seek to negative position, clamp to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Go to next track, check position and state
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("t2", player.getCurrentTrack().getTitle());
        
        // Try to go next on last track, expect false
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("t2", player.getCurrentTrack().getTitle());
        
        // Go to previous track, check position and state
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("t1", player.getCurrentTrack().getTitle());
        
        // Try to go previous on first track, expect false
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals("t1", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);
        
        // Initial volume is 50%
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        // Increase volume beyond max, clamp to 100%
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        
        // Decrease volume below min, clamp to 0%
        player.setVolume(-20);
        assertEquals(0, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Mute player, check effective volume
        player.mute();
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute player, check effective volume
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Still 0% because volume is 0
        
        // Set volume to 75% while unmuted
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        
        // Mute player again, check effective volume
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainMethod() {
        // Call Main.main, expect no exceptions and clean return
        Main.main(new String[0]);
        // Since the main method is minimal and deterministic, we just need to verify it runs
        // without errors. Additional checks can be performed within main or through other tests.
    }
}