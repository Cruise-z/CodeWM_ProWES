import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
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
    public void testPlayerTickProgression() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Play the player
        player.play();

        // Tick with 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick with another 600ms should stop the player at the end of the track
        player.tick(600);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekNavigation() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        Main.Player player = new Main.Player(playlist);

        // Seek to 500ms in the first track
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Seek out of bounds should clamp to track duration
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Seek negative position should clamp to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerVolumeMute() {
        // Create a playlist and player
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of bounds should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume out of bounds should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}