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

        // Tick with 600ms more, reaching end of track
        player.tick(600);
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

        // Seek to 200ms
        assertEquals(200L, player.seek(200L));

        // Next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1500L, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seeking beyond track duration
        assertEquals(1000L, player.seek(2000L));

        // Seeking below 0
        assertEquals(0L, player.seek(-100L));

        // Move to next track from last track
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move to previous track from first track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testPlayerVolumeAndMute() {
        // Setup
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);
        Main.Player player = new Main.Player(playlist);

        // Initial volume is 50
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 150, clamped to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to -10, clamped to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}