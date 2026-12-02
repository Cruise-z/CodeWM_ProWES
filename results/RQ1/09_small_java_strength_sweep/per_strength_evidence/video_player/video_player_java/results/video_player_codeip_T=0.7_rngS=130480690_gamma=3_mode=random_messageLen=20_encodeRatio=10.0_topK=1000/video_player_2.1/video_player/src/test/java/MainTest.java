import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 7000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 7000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());
        
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());
        
        player.seek(10000); // Beyond duration should clamp to 5000
        assertEquals(5000, player.getPositionMs());
        
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
        
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.previous()); // Should not go before 0
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
        
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next()); // Should not go beyond the last track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        
        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        player.setVolume(105); // Above max volume
        assertEquals(100, player.getVolume());
        
        player.setVolume(-5); // Below min volume
        assertEquals(0, player.getVolume());
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    void testMainMethod() {
        // This test just ensures that Main.main runs without throwing an exception.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }
}