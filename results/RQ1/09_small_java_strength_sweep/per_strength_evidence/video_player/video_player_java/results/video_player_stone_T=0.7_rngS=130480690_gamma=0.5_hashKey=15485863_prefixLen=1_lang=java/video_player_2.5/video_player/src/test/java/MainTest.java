import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayAndPause() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the playlist
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the playlist
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the playlist
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance the playback by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance the playback by another 600ms
        player.tick(600);
        assertEquals(1000, player.getPositionMs());  // Should clamp to track duration
        assertEquals(Main.State.STOPPED, player.getState());  // Should stop after reaching end-of-track
    }

    @Test
    public void testPlayerSeekNavigationBounds() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the playlist
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to 500ms
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek to -100ms, should clamp to 0ms
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seek to 2000ms, should clamp to track duration 1000ms
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Move to the next track, should stop and position reset to 0ms
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Move to the previous track, should stop and position reset to 0ms
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeMuteControl() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume and effective volume should be 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player, effective volume should be 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume should be 75 again
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Attempt to set volume out of bounds
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());
    }
}