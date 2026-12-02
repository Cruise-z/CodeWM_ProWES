
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateTransitions() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick should not change position in PAUSED state
        player.tick(100);
        assertEquals(500L, player.getPositionMs());

        // Stop should transition to STOPPED and reset position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within the track bounds
        player.play();
        player.seek(700);
        assertEquals(700L, player.getPositionMs());

        // Seek beyond the track duration should clamp to duration
        player.seek(1200);
        assertEquals(1000L, player.getPositionMs());

        // Seek before the track start should clamp to 0
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        // Next should move to the next track and reset position
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1500L, player.getDurationMs());

        // Previous should move back to the previous track and reset position
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());

        // Trying to go previous when already on the first track should fail
        assertFalse(player.previous());

        // Trying to go next when already on the last track should fail
        player.next();
        player.next();
        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        // Create a playlist and add a track
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Volume should be clamped between 0 and 100
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Setting volume above 100 should clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Setting volume below 0 should clamp to 0
        player.setVolume(-50);
        assertEquals(0, player.getVolume());

        // Mute should set effective volume to 0
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore effective volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        // Calling Main.main should run without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}