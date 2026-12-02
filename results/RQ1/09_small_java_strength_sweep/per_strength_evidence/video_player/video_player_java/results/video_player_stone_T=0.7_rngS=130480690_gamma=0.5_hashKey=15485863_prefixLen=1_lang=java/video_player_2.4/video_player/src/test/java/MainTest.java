import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayAndPause() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();
        
        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        
        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);
        
        // Play the playlist
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        // Pause the playback
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        // Play again after pause
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();
        
        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        
        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);
        
        // Play the playlist
        player.play();
        
        // Advance the playback by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        // Advance the playback by another 500ms to the end
        player.tick(500);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekBounds() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();
        
        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        
        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);
        
        // Seek to within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        
        // Seek to below lower bound
        player.seek(-1);
        assertEquals(0, player.getPositionMs());
        
        // Seek to above upper bound
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testPlayerNavigationBounds() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();
        
        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);
        
        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);
        
        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        
        // Move to the next track again (should stop)
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        
        // Move to the previous track again (should stop)
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();
        
        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        
        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);
        
        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Set volume below lower bound
        player.setVolume(-1);
        assertEquals(0, player.getVolume());
        
        // Set volume above upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        
        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}