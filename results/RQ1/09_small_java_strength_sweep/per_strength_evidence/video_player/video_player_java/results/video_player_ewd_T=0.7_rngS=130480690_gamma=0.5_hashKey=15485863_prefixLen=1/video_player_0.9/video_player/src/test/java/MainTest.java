import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the track
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the track
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the track
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick beyond the track duration should stop the player
        player.tick(1501);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getPositionMs()); // Clamped to track duration
    }

    @Test
    public void testPlayerSeekNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within the track duration
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek outside the track duration should clamp
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move previous when already at the first track
        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move next when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume below minimum
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Set volume above maximum
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}