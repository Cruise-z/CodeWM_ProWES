import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Second Track", 2000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Second Track", 2000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        // Seek within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond upper bound
        player.seek(1500);
        assertEquals(1000, player.getPositionMs()); // Clamps to duration of current track

        // Seek negative
        player.seek(-100);
        assertEquals(0, player.getPositionMs()); // Clamps to lower bound

        // Move to next track
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to previous track
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move next past last track
        assertFalse(player.next());

        // Move previous before first track
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeAndMuteControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);

        playlist.add(track1);
        
        Main.Player player = new Main.Player(playlist);
        
        // Volume control
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        // Volume clamp up
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        
        // Volume clamp down
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Mute/Unmute
        player.unmute();
        assertFalse(player.isMuted());
        
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        
        // Volume does not affect effective volume when muted
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        
        assertEquals(75, player.getEffectiveVolume());
    }
    
    @Test
    public void testStateMachineProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo", 1000);

        playlist.add(track1);
        
        Main.Player player = new Main.Player(playlist);
        
        // Start from stopped
        assertEquals(Main.State.STOPPED, player.getState());

        // Transition to playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(150);
        assertEquals(150, player.getPositionMs());

        // Tick beyond track duration clamps position and stops playback
        player.tick(1500);
        assertEquals(1000, player.getPositionMs()); // Clamps to duration of current track
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot seek past duration
        player.seek(1500);
        assertEquals(1000, player.getPositionMs()); // Clamps to duration of current track

        // Pause/Play transitions
        player.play();
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());

        // Stop resets position
        assertEquals(0, player.getPositionMs());
    }
}