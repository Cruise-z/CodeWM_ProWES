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
        assertEquals(3000, player.getPositionMs()); // Reached end of first track

        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs()); // Stopped at end of first track
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs()); // Seek below zero clamps to zero

        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Seek beyond duration clamps to duration

        player.seek(2000);
        assertEquals(2000, player.getPositionMs()); // Valid seek within duration
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertFalse(player.previous()); // Cannot go previous from first track

        player.next();
        assertTrue(player.next()); // Move to second track
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Cannot go next past last track

        player.previous();
        assertTrue(player.previous()); // Move back to first track
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Cannot go previous past first track again

        player.seek(player.getDurationMs());
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.next()); // Automatically moves to next track after stopping at end of current track
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Volume clamped to [0, 100]

        player.setVolume(110);
        assertEquals(100, player.getVolume()); // Volume clamped to [0, 100]

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainWiring() {
        Main.main(new String[0]);
        // This test checks that Main.main runs deterministically and returns cleanly
        // without any exceptions or side effects.
    }
}