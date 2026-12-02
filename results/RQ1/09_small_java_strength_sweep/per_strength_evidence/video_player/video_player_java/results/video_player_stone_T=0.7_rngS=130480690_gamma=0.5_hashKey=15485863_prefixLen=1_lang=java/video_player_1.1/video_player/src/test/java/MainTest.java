import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Play the player again
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        Main.Player player = new Main.Player(playlist);

        // Play the player
        player.play();

        // Tick the player by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick the player by another 600ms, reaching the end of the track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the next track
        player.next();
        player.play();

        // Tick the player by 2000ms, exceeding the duration of the track
        player.tick(2000);
        assertEquals(1500, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        Main.Player player = new Main.Player(playlist);

        // Seek to a valid position within the first track
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek to a position beyond the duration of the first track
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek to a negative position
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(1500, player.getDurationMs());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Try to move to the previous track again, should fail
        assertFalse(player.previous());

        // Try to move to the next track beyond the last track, should fail
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testPlayerVolumeAndMute() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Set volume to a valid level
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume above maximum
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Set volume below minimum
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

        // Mute the player again and check effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}