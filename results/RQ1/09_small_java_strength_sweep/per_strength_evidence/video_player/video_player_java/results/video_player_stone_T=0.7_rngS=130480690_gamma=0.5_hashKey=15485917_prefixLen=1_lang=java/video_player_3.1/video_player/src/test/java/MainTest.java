import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[]{});
        // This is a basic check to ensure the demo wiring does not throw exceptions.
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        
        player.play();
        player.tick(6000);  // This should stop the playback because we exceed track1 duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(-1000);  // Clamps to 0
        assertEquals(0, player.getPositionMs());

        player.seek(15000);  // Clamps to duration of track1
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());  // Playback stops at end of track1
        
        player.next();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1, player.getCurrentIndex());
        
        player.previous();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        
        while (player.next()) {}  // Navigate to the last track
        assertFalse(player.next());  // No further navigation possible
        assertEquals(Main.State.STOPPED, player.getState());  // Playback stops at end of playlist
        
        assertFalse(player.previous());  // No previous tracks available
        assertEquals(Main.State.STOPPED, player.getState());  // Playback stops at start of playlist
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);
        
        Main.Player player = new Main.Player(playlist);
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.setVolume(120);  // Clamps to 100
        assertEquals(100, player.getVolume());
        
        player.setVolume(-10);  // Clamps to 0
        assertEquals(0, player.getVolume());
        
        player.setVolume(50);
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}