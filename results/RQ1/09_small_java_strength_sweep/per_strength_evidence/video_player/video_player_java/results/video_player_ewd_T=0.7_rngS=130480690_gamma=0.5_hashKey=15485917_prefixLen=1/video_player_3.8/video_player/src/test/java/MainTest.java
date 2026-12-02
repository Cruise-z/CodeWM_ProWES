import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        Main main = new Main();
        assertNotNull(main);

        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);

        playlist.add(track1);
        assertEquals(1, playlist.size());
        assertEquals(track1, playlist.get(0));

        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Sample", 1500);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Seek within bounds
        player.play();
        long newPosition = player.seek(800);
        assertEquals(800, newPosition);

        // Seek beyond upper bound
        newPosition = player.seek(1200);
        assertEquals(1000, newPosition);
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek beyond lower bound
        player.next();
        newPosition = player.seek(-1);
        assertEquals(0, newPosition);

        // Navigate to the next track
        boolean nextTrackSuccess = player.next();
        assertTrue(nextTrackSuccess);
        assertEquals(track2, player.getCurrentTrack());
        
        // Navigate to the previous track
        boolean previousTrackSuccess = player.previous();
        assertTrue(previousTrackSuccess);
        assertEquals(track1, player.getCurrentTrack());
        
        // Navigate to the next track again and stop
        nextTrackSuccess = player.next();
        assertTrue(nextTrackSuccess);
        newPosition = player.seek(1500);
        assertEquals(1500, newPosition);
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to the next track again and fail
        nextTrackSuccess = player.next();
        assertFalse(nextTrackSuccess);
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to the previous track again and fail
        boolean previousTrackFail = player.previous();
        assertFalse(previousTrackFail);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        // Default Volume
        assertEquals(50, player.getVolume());
        
        // Volume Clamping
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Volume Mute/Unmute
        player.setVolume(75);
        assertFalse(player.isMuted());
        
        player.mute();
        assertTrue(player.isMuted());
        
        player.unmute();
        assertFalse(player.isMuted());
        
        // Effective Volume
        player.setVolume(75);
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
    
    @Test
    public void testStateMachineTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        // Initial State
        assertEquals(Main.State.STOPPED, player.getState());

        // Play Transition
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause Transition
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop Transition
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());

        // Tick While Paused/Stopped Should Not Move Position
        player.tick(1000);
        assertEquals(0, player.getPositionMs());
        
        // Tick While Playing Should Advance Position
        player.play();
        long originalPosition = player.getPositionMs();
        player.tick(1000);
        long newPosition = player.getPositionMs();
        assertEquals(1000, newPosition - originalPosition);

        // Tick Beyond Duration Should Auto-Stop
        originalPosition = player.getPositionMs();
        player.tick(1000000);
        newPosition = player.getPositionMs();
        assertEquals(1000, newPosition);
        assertEquals(Main.State.STOPPED, player.getState());

    }
}