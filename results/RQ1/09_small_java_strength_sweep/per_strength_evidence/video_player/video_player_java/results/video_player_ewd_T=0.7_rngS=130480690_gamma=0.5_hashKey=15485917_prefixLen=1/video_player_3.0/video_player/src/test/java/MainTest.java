import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        assertEquals(Main.Player.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertFalse(player.isMuted());
        
        player.tick(600); // This should move past the duration of the track
        assertEquals(1000, player.getPositionMs()); // Position should clamp to the duration
        assertEquals(Main.Player.State.STOPPED, player.getState()); // Should stop after reaching the duration
    }

    @Test
    public void testSeekAndBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        player.play();
        player.seek(-100); // Seek before the start of the track
        assertEquals(0, player.getPositionMs()); // Position should be clamped to 0

        player.seek(1500); // Seek past the duration of the track
        assertEquals(1000, player.getPositionMs()); // Position should be clamped to the duration
        assertEquals(Main.Player.State.STOPPED, player.getState()); // Should stop after reaching the duration
    }

    @Test
    public void testNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);

        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);
        
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        
        player.previous(); // Should stop since we're already at the first track
        assertEquals(Main.Player.State.STOPPED, player.getState());

        player.next();
        player.next();
        player.next(); // Should stop since we're already at the last track
        assertEquals(Main.Player.State.STOPPED, player.getState());

    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);

        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.setVolume(150); // Volume greater than 100
        assertEquals(100, player.getVolume());
        
        player.setVolume(-10); // Volume less than 0
        assertEquals(0, player.getVolume());
        
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}