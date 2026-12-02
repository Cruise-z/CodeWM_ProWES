import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayAndStop() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Test Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and check state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop and check state
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Test Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Play and tick
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick until end
        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekClamping() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Test Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Seek within valid range
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek below lower bound
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek above upper bound
        player.seek(1100);
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testPlayerNavigationBounds() {
        // Create a playlist with two tracks
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Test Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Test Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move previous when already at first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move next when already at last track
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Create a player
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Test Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        assertEquals(50, player.getVolume());

        // Set volume within valid range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume below lower bound
        player.setVolume(-1);
        assertEquals(0, player.getVolume());

        // Set volume above upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute and check effective volume
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and check effective volume
        player.unmute();
        assertEquals(100, player.getEffectiveVolume());

        // Mute and check effective volume again
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}