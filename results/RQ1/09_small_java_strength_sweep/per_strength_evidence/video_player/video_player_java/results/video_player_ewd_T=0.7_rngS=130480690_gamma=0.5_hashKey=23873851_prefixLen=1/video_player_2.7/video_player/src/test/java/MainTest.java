import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that the main method runs without errors
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("track1", "Sample Track", 2000);
        playlist.add(track);

        Main.Player player = new Main.Player(playlist);
        
        // Initial state
        assertEquals(Main.State.STOPPED, player.getState());
        
        // Play
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        // Tick and check position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        
        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "First Track", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Second Track", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        
        // Seek within bounds
        player.seek(1000L);
        assertEquals(1000L, player.getPositionMs());
        
        // Seek out of upper bounds
        player.seek(5000L);
        assertEquals(2000L, player.getPositionMs());
        
        // Seek out of lower bounds
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());
        
        // Next track
        player.next();
        assertEquals(track2, player.getCurrentTrack());
        
        // Previous track
        player.previous();
        assertEquals(track1, player.getCurrentTrack());
        
        // Attempt to go previous when already on first track
        assertFalse(player.previous());
        
        // Attempt to go next when already on last track
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("track1", "Sample Track", 2000);
        playlist.add(track);

        Main.Player player = new Main.Player(playlist);
        
        // Initial volume
        assertEquals(50, player.getVolume());
        
        // Set valid volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Set volume too high
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        // Set volume too low
        player.setVolume(-50);
        assertEquals(0, player.getVolume());
        
        // Mute and unmute
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testEndOfTrackStop() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("track1", "Sample Track", 2000);
        playlist.add(track);

        Main.Player player = new Main.Player(playlist);
        player.play();
        
        // Tick past end of track
        player.tick(2500L);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000L, player.getPositionMs());
    }

    @Test
    public void testDeterministicClock() {
        Main.DeterministicClock clock = new Main.DeterministicClock();
        
        // Initial time
        assertEquals(0L, clock.now());
        
        // Advance time
        clock.advance(1000L);
        assertEquals(1000L, clock.now());
        
        // Advance further
        clock.advance(500L);
        assertEquals(1500L, clock.now());
        
        // Reset time
        clock.reset();
        assertEquals(0L, clock.now());
    }
}