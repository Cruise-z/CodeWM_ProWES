import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateMachine() {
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
        player.tick(1000); // Should not advance position when paused
        assertEquals(2000, player.getPositionMs());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 7000));
        
        Main.Player player = new Main.Player(playlist);
        
        player.play();
        player.seek(4000);
        assertEquals(4000, player.getPositionMs());
        player.seek(6000); // Beyond track duration
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop at end of track
        
        player.seek(0);
        assertEquals(0, player.getPositionMs());
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(7000, player.getDurationMs());
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(5000, player.getDurationMs());
        assertFalse(player.previous()); // At first track
        assertFalse(player.next()); // At last track
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after navigation
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        
        Main.Player player = new Main.Player(playlist);
        
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(105); // Above max volume
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(-5); // Below min volume
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test checks that Main.main completes without errors
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}