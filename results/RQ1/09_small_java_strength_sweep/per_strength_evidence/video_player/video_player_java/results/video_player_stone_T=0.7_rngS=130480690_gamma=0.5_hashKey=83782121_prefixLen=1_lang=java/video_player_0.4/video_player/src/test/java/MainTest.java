import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist and player before each test
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop should transition to STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        // Start playing
        player.play();

        // Tick should progress position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick past end of track should stop player and set position to duration
        player.tick(600); // Total 1100ms, track duration is 1000ms
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekNavigation() {
        // Seek to middle of track
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond track duration should clamp to duration
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());

        // Seek negative should clamp to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Next should move to next track and reset position
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(2000, player.getDurationMs());

        // Previous should move to previous track and reset position
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        // Previous at first track should fail and stay at position 0
        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeMute() {
        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Mute should set effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of bounds should clamp to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Set volume out of bounds should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}