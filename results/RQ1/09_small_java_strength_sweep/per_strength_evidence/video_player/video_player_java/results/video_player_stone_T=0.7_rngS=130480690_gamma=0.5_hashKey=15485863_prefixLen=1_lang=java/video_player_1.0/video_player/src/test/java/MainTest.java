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
        assertEquals(0L, player.getPositionMs());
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

        // Advance by 500ms
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        // Advance beyond track duration should stop at the end
        player.tick(2000L);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within the track bounds
        player.seek(1500L);
        assertEquals(1500L, player.getPositionMs());

        // Seek beyond the track duration should clamp to the end
        player.seek(2500L);
        assertEquals(2000L, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to move to the previous track beyond bounds should fail
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());

        // Attempt to move to the next track beyond bounds should fail
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(3000L, player.getPositionMs());
    }

    @Test
    public void testPlayerVolumeMute() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50
        assertEquals(50, player.getVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of bounds should clamp to 100
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Set volume out of bounds should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}