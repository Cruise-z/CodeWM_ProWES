import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        
        // Advance time
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500, player.getPositionMs());
        
        // Play the player again
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());
        
        // Advance time until end of track
        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        player.play();
        
        // Seek to middle of track
        assertEquals(0, player.seek(500));
        assertEquals(500, player.getPositionMs());
        
        // Seek past end of track
        assertEquals(1000, player.seek(1500));
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
        
        // Previous track
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        
        // Try to go previous when already at the first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        
        // Try to go next when already at the last track
        player.seek(999);
        player.tick(1);
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
        assertFalse(player.next());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        
        Main.Player player = new Main.Player(playlist);
        
        // Initial volume
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        // Set volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        
        // Mute
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        
        // Set volume beyond bounds
        assertThrows(IllegalArgumentException.class, () -> player.setVolume(-10));
        assertThrows(IllegalArgumentException.class, () -> player.setVolume(110));
    }

    @Test
    void testMainDemoWiring() {
        // This test just ensures that the main method runs without exceptions
        Main.main(new String[]{});
    }
}