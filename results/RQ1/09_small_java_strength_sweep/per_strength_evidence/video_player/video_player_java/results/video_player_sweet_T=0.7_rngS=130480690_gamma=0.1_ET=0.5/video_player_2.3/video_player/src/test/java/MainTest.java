
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state check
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
    }

    @Test
    public void testPlayerTick() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance time
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance time beyond duration
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek out of bounds (lower)
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek out of bounds (higher)
        player.seek(2000);
        assertEquals(0, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try to move out of bounds (next)
        assertFalse(player.next());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Try to move out of bounds (previous)
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of bounds (lower)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume out of bounds (higher)
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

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