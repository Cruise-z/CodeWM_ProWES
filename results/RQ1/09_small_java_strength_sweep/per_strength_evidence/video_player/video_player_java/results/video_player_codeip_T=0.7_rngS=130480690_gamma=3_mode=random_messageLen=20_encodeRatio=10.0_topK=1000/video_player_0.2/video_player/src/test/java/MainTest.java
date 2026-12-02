import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Play and tick
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        // Pause and tick
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(1500, player.getPositionMs());

        // Resume and tick
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(2000, player.getPositionMs());

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        // Seek within track bounds
        player.play();
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek beyond track bounds
        player.seek(4000);
        assertEquals(3000, player.getPositionMs());
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Navigate to next track
        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        // Navigate to previous track
        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        // Try navigating out of bounds
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Set valid volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume below minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above maximum
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute and check effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and check effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test checks that Main.main runs without errors
        Main.main(new String[]{});
    }
}