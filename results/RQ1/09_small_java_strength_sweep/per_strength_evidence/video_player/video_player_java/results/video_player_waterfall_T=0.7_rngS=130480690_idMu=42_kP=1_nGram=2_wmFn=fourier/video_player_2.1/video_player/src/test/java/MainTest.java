import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayPauseStop() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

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
    }

    @Test
    public void testTickProgression() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();

        // Advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance another 600ms, should stop at the end
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek to 500ms
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond duration, should clamp to duration
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek to negative position, should clamp to 0
        player.seek(-100);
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

        // Try to move previous from first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Try to move next from last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume to 110, should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to -10, should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player, effective volume should be 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player, effective volume should be original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume to 50 after unmute
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
    }
}