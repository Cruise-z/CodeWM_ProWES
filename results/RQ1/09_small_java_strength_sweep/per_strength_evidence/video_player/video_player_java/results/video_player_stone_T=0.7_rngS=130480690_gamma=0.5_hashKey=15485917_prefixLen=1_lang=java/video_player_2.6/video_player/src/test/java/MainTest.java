import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);  // Halfway through track 1
        assertEquals(1500, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        player.tick(1500);  // End of track 1
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        player.tick(1000);  // First second of track 2
        assertEquals(1000, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        player.stop();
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
        
        // Seek outside bounds
        player.seek(-1);
        assertEquals(0, player.getPositionMs());
        
        player.seek(4000);
        assertEquals(3000, player.getPositionMs());  // Clamps to duration
        
        // Navigate to next track
        player.next();
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        
        // Navigate to previous track
        player.previous();
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
        
        // Navigate out of bounds
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next());
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        
        // Volume control
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        
        // Mute/Unmute
        player.unmute();
        assertEquals(0, player.getEffectiveVolume());
        
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
        
        player.setVolume(100);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        // This is a basic check to ensure the entry point runs without errors
        // Detailed checks are done in other tests
    }
}