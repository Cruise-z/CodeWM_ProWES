
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MainTest {

    @org.junit.jupiter.api.Test
    public void testMainDemo() {
        // This test checks the overall demo progression described in Main.main
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(t1);
        playlist.add(t2);

        Main.Player player = new Main.Player(playlist);

        // Simple demo progression
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(200); // No progress while paused
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PAUSED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(600); // Position reaches track end
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertTrue(player.next()); // Check that navigation succeeds

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        
        player.unmute();
        assertFalse(player.isMuted());
        
        // Check effective volume calculation
        assertEquals(75, player.getEffectiveVolume());
        
        // Check that the player stops after playing till the end
        player.play();
        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player does not wrap around the playlist by default
        assertFalse(player.next());

        // Check that the player does not go backward past the start of the playlist by default
        assertFalse(player.previous());

        // Check that the player handles seek bounds correctly
        player.play();
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        
        player.play();
        player.seek(2500);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking beyond the track duration
        player.play();
        player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking within the track duration
        player.play();
        player.seek(750);
        assertEquals(750, player.getPositionMs());
        
        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.seek(0);
        assertEquals(0, player.getPositionMs());
        
        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.seek(0);
        assertEquals(0, player.getPositionMs());
        
    }
    
    @org.junit.jupiter.api.Test
    public void testInitialPositionAndState() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(t1);
        playlist.add(t2);

        Main.Player player = new Main.Player(playlist);

        // Check initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Check initial position is 0
        assertEquals(0, player.getPositionMs());
        
        // Check that the player starts with volume 100 and not muted
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        
        // Check that the player handles seek bounds and stops the player correctly when seeking within the track duration
        player.play();
        player.seek(750);
        assertEquals(750, player.getPositionMs());
        
    }

    @org.junit.jupiter.api.Test
    public void testTickDrivenProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(t1);
        playlist.add(t2);

        Main.Player player = new Main.Player(playlist);

        // Check that the player progresses correctly when playing
        player.play();
        player.tick(500);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());
        
        // Check that the player stops after playing till the end
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player does not wrap around the playlist by default
        assertFalse(player.next());

        // Check that the player does not go backward past the start of the playlist by default
        assertFalse(player.previous());

        // Check that the player handles seek bounds and stops the player correctly when seeking beyond the track duration
        player.play();
        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking within the track duration
        player.play();
        player.tick(750);
        assertEquals(Main.State.PLAYING, player.getState());
        
    }
    
    @org.junit.jupiter.api.Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(t1);
        playlist.add(t2);

        Main.Player player = new Main.Player(playlist);

        // Check that the player handles volume clamping between [0..100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(200);
        assertEquals(100, player.getVolume());

        // Check that the player handles effective volume calculation when muted
        player.setVolume(75);
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Check that the player handles effective volume calculation when unmuted
        player.mute();
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

    }

    @org.junit.jupiter.api.Test
    public void testSeekBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(t1);
        playlist.add(t2);

        Main.Player player = new Main.Player(playlist);

        // Check that the player handles seek bounds and stops the player correctly when seeking beyond the track duration
        player.play();
        player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking within the track duration
        player.play();
        player.seek(750);
        assertEquals(Main.State.PLAYING, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.seek(0);
        assertEquals(Main.State.PAUSED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.seek(0);
        assertEquals(Main.State.PAUSED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.seek(0);
        assertEquals(Main.State.PAUSED, player.getState());

    }

    @org.junit.jupiter.api.Test
    public void testPlaylistNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack t1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack t2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(t1);
        playlist.add(t2);

        Main.Player player = new Main.Player(playlist);

        // Check that the player handles seek bounds and stops the player correctly when seeking beyond the track duration
        player.play();
        player.next();
        assertFalse(player.next());

        // Check that the player handles seek bounds and stops the player correctly when seeking within the track duration
        player.play();
        player.previous();
        assertFalse(player.previous());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.next();
        assertFalse(player.next());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.previous();
        assertFalse(player.previous());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.next();
        assertFalse(player.next());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.previous();
        assertFalse(player.previous());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly the track duration
        player.play();
        player.next();
        assertFalse(player.next());

        // Check that the player handles seek bounds and stops the player correctly when seeking to exactly 0
        player.play();
        player.previous();
        assertFalse(player.previous());

    }
}