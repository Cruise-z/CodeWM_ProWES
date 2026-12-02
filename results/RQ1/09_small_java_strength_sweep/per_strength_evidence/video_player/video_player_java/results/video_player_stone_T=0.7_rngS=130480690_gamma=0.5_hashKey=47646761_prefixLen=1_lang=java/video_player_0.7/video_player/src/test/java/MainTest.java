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
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        // Initial state should be STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should change state to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should progress positionMs
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause should change state to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500, player.getPositionMs()); // Position should remain unchanged

        // Play should resume from paused state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Stop should change state to STOPPED and reset positionMs
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndBounds() {
        // Seek within track bounds
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek beyond track duration should clamp to duration
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());

        // Seek negative time should clamp to 0
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigation() {
        // Next should move to the next track and reset position
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Previous should move to the previous track and reset position
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Cannot go previous from the first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        // Cannot go next from the last track
        player.seek(2000); // Move to the end of the first track
        player.tick(1); // Ensure we're at the end
        assertFalse(player.next());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(2000, player.getPositionMs());

        // Next after reaching the end of a track should go to the next track and reset position
        player.tick(1); // Move past the end of the first track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        // Volume should be clamped between 0 and 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute should set effective volume to 0
        player.setVolume(75);
        player.mute();
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute should restore effective volume
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}