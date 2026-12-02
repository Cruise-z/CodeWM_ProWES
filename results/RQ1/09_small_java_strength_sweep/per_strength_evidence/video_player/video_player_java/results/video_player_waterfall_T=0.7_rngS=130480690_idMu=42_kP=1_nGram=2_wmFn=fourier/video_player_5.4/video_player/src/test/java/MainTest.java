import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerStateTransitions() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Play again should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop should transition to STOPPED and reset position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testTickProgression() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();

        // Tick with 500ms should advance position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Tick with 600ms should stop the player since it exceeds track duration
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);

        // Seek to a position within the first track
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Seek beyond the duration should clamp to track duration
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        // Move to previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        // Move to next track again
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        // Move beyond the last track should stop the player
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50
        assertEquals(50, player.getVolume());

        // Volume should be clamped to [0, 100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Volume should be correctly set within valid range
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        // Unmute should restore the previous volume level
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}