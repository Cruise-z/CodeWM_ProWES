import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs()); // Position should not change while paused

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2000);
        assertEquals(3000, player.getPositionMs()); // Reached end of track 1

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(1000);

        assertEquals(1000, player.seek(2000)); // Valid seek within track duration
        assertEquals(2000, player.getPositionMs());

        assertEquals(3000, player.seek(4000)); // Seek beyond track duration clamps to max
        assertEquals(3000, player.getPositionMs());

        assertEquals(0, player.seek(-1000)); // Seek below zero clamps to min
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        player.tick(1000);

        assertTrue(player.next()); // Move to track 2
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs()); // Position resets on navigation
        assertEquals(Main.State.STOPPED, player.getState()); // State resets on navigation

        assertFalse(player.previous()); // Cannot move before first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.seek(2000);
        assertTrue(player.next()); // Move back to track 2 after seek
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous()); // Move back to track 1
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(105);
        assertEquals(100, player.getVolume()); // Volume clamps to 100
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Volume clamps to 0
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume remains at 0
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}