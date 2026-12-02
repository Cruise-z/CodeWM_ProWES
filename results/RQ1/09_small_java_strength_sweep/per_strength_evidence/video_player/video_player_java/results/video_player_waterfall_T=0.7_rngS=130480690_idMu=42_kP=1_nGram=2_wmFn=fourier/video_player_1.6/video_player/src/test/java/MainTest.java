import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the player
        player.play();

        // Tick 500ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Tick another 600ms, should reach end of track and stop
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek to 500ms
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Seek beyond duration, should clamp to duration
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        // Seek before 0, should clamp to 0
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());

        // Try moving previous when already at the first track
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());

        // Try moving next when already at the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testPlayerVolumeControl() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player, effective volume should be 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume should be the set volume
        player.unmute();
        assertFalse(player.isMuted());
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
    }
}