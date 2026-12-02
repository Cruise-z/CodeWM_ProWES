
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

        // Tick should advance position within the track
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick should not change position while paused
        player.tick(100);
        assertEquals(500, player.getPositionMs());

        // Stop should transition to STOPPED and reset position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Seek within the current track
        player.seek(200);
        assertEquals(200, player.getPositionMs());

        // Seek beyond the track duration should clamp to duration
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());

        // Move to the next track and reset position
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Move to the previous track and reset position
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Attempting to move previous on the first track should fail
        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Attempting to move next on the last track should fail
        player.seek(1000);
        player.tick(500);
        player.play();
        player.tick(1000);
        assertFalse(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        // Create a playlist and add tracks
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));

        // Create a player with the playlist
        Main.Player player = new Main.Player(playlist);

        // Volume should be clamped between 0 and 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute should restore effective volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        // Setting volume while muted should not affect effective volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // This test checks that Main.main runs deterministically and returns cleanly
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}