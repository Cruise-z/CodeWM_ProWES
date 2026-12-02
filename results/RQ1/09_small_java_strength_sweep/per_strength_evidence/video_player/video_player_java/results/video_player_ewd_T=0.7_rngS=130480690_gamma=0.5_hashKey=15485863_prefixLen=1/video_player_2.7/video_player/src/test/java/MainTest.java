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

        // Pause the playlist
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media track to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Play the playlist
        player.play();

        // Advance the playback by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance the playback by 600ms to reach the end
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekClamping() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media track to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek to a valid position
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek to a position past the end
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());

        // Seek to a negative position
        player.seek(-1);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerNavigationBounds() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media tracks to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());  // State should be stopped after navigating

        // Next track again should fail (end of playlist)
        assertFalse(player.next());
        assertEquals(2, player.getCurrentIndex());  // currentIndex is out of bound but stays at the last track index + 1
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous track
        assertTrue(player.previous());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous track again should fail (start of playlist)
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        // Create a playlist
        Main.Playlist playlist = new Main.Playlist();

        // Add media track to the playlist
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Set volume within range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume too high
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume too low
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

        // Effective volume when muted
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Effective volume when unmuted
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testPlayerMainEntryPoint() {
        // Main entry point should run without exceptions and side effects
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}