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
        
        // Advance time
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        // Resume playing after pause
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        // Advance time further
        player.tick(600); // This should stop the player since total elapsed is 1100ms > track 1 duration 1000ms
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        // Seek to middle of track 1
        assertEquals(500, player.seek(500));
        assertEquals(500, player.getPositionMs());
        
        // Seek beyond the end of track 1
        assertEquals(1000, player.seek(1500));
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after seeking beyond the end
        
        // Play the next track
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after navigation
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(playlist.get(1), player.getCurrentTrack()); // Should be on track 2 now
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Initial volume check
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        // Mute and unmute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        // Volume clamping
        player.setVolume(105);
        assertEquals(100, player.getVolume());
        
        player.setVolume(-5);
        assertEquals(0, player.getVolume());
    }
}