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
        MediaTrack track1 = new MediaTrack("track1", "Song One", 30000); // 30 seconds
        MediaTrack track2 = new MediaTrack("track2", "Song Two", 45000); // 45 seconds
        playlist.add(track1);
        playlist.add(track2);

        // Initialize player with the playlist
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initially, player should be stopped
        assertEquals(Player.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Player.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Player.State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Player.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        // Play the player
        player.play();

        // Tick for 15 seconds
        player.tick(15000);
        assertEquals(15000, player.getPositionMs());

        // Tick for another 15 seconds
        player.tick(15000);
        assertEquals(30000, player.getPositionMs());

        // Should not go beyond the track duration
        player.tick(10000);
        assertEquals(30000, player.getPositionMs());
        assertEquals(Player.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamp() {
        // Play the player
        player.play();

        // Seek to 25 seconds
        player.seek(25000);
        assertEquals(25000, player.getPositionMs());

        // Seek to 50 seconds, should clamp to 30 seconds (end of track 1)
        player.seek(50000);
        assertEquals(30000, player.getPositionMs());

        // Seek to -10 seconds, should clamp to 0 seconds
        player.seek(-10000);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        // Play the first track
        player.play();
        assertEquals(0, player.getCurrentIndex());

        // Next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Cannot navigate before first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Navigate to last track and then next, should remain at last track
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Reset position and state on next/previous
        player.seek(10000);
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        // Default volume is 50%
        assertEquals(50, player.getVolume());

        // Set volume to 75%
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

        // Set volume to 110%, should clamp to 100%
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Set volume to -10%, should clamp to 0%
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}