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
    public void testPlayerStop() {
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
        
        // Stop the playback
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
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
        
        // Seek to the beginning
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        
        // Seek within the bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        
        // Seek to the end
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
        
        // Next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        
        // Next track at the end of the playlist
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        
        // Previous track at the start of the playlist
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
        
        // Set valid volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Set invalid volume below 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Set invalid volume above 100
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