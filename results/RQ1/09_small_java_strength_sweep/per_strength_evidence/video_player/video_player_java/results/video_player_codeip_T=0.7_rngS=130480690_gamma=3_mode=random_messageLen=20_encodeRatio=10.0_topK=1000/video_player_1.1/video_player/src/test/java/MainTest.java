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
        player.tick(1000); // Should not change position when paused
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
        
        player.seek(-1000); // Seeking below zero should clamp to 0
        assertEquals(0, player.getPositionMs());
        player.seek(6000); // Seeking above duration should clamp to duration
        assertEquals(5000, player.getPositionMs());
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());
        
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        
        assertFalse(player.previous()); // Cannot go before the first track
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next()); // Cannot go past the last track
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        Main.Player player = new Main.Player(new Main.Playlist());
        
        player.setVolume(-10); // Volume below 0 should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.setVolume(110); // Volume above 100 should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[0]); // Should run without errors and return cleanly
    }
}