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
        // Initially player is stopped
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
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        // Play the first track
        player.play();
        assertEquals(0, player.getCurrentIndex());

        // Tick 15 seconds
        player.tick(15000);
        assertEquals(15000, player.getPositionMs());

        // Tick another 16 seconds, should stop at end of track
        player.tick(16000);
        assertEquals(30000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        // Play the first track
        player.play();

        // Seek to 25 seconds
        player.seek(25000);
        assertEquals(25000, player.getPositionMs());

        // Next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try to previous again, should fail and stay on first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Try to next past last track, should fail and stay on last track
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        // Initially volume is 50%
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume to 75%
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume to 110% (should clamp to 100%)
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to -10% (should clamp to 0%)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}