import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayAndPause() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the playlist
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance the playback
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause the playback
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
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

        // Play the playlist
        player.play();

        // Seek within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond upper bound
        player.seek(1100);
        assertEquals(1000, player.getPositionMs());

        // Seek below lower bound
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerNextPrevious() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the playlist
        player.play();

        // Move to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move to the previous track again, should be stopped
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the next track again, should be stopped
        assertFalse(player.next());
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeMute() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume check
        assertEquals(50, player.getVolume());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume below lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Volume is clamped after unmuting
        player.setVolume(110);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(100, player.getEffectiveVolume());
    }
}