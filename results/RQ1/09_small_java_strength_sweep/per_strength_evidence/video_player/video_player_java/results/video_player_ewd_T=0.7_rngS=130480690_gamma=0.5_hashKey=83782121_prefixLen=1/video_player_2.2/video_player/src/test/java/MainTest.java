import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Song One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 7000);
        playlist.add(track1);
        playlist.add(track2);

        // Initialize a player with the sample playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Player.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());

        player.tick(2500); // Advance 2.5 seconds
        assertEquals(2500, player.getPositionMs());

        player.pause();
        assertEquals(Player.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Player.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        assertEquals(5000, player.getDurationMs());

        player.seek(1000); // Seek to 1 second
        assertEquals(1000, player.getPositionMs());

        player.seek(-1); // Seeking below zero should clamp to 0
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Seeking beyond duration should clamp to duration
        assertEquals(5000, player.getPositionMs());

        assertTrue(player.next()); // Navigate to next track
        assertEquals(7000, player.getDurationMs());
        assertEquals(0, player.getPositionMs()); // Position resets

        assertFalse(player.next()); // No next track available
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous()); // Navigate to previous track
        assertEquals(5000, player.getDurationMs());
        assertEquals(0, player.getPositionMs()); // Position resets

        assertFalse(player.previous()); // No previous track available
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Setting above max should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Setting below min should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30); // Normal volume setting
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
    }

    @Test
    public void testEndOfTrackStop() {
        player.play();
        player.tick(5000); // Advance to end of track
        assertEquals(Player.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        player.next(); // Should remain at last track since no next track available
        assertEquals(1, player.getCurrentIndex());

        player.seek(3000); // Seeking should reset position and set to STOPPED
        assertEquals(3000, player.getPositionMs());
        player.stop();
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }
}