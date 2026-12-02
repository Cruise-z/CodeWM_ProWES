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

        // Play should transition to PLAYING again
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stop should transition to STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayerTickProgression() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();

        // Tick with 500ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick beyond the duration should stop the player
        player.tick(500);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayerSeekAndNavigation() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();

        // Seek to a position within the current track
        player.seek(200);
        assertEquals(200L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek beyond the current track's duration should clamp to the end of the track
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1500L, player.getDurationMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move to the previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(Main.State.PLAYPING, player.getState());

        // Move to the next track again
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1500L, player.getDurationMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Move to the next track when at the last track should stop the player
        assertFalse(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to the previous track when at the first track should stop the player
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayerVolumeAndMute() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Initial volume and mute state
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to a new level within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume below the lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above the upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertEquals(100, player.getVolume());
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}