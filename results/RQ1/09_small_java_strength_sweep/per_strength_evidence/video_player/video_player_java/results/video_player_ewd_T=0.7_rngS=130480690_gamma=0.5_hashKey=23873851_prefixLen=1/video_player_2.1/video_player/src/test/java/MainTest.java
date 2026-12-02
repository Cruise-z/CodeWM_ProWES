import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("1", "First Track", 3000);
        track2 = new Main.MediaTrack("2", "Second Track", 4000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.Player.State.PAUSED, player.getState());

        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(2500);
        assertEquals(2500L, player.getPositionMs());
        player.tick(500);
        assertEquals(3000L, player.getPositionMs()); // Should clamp to track duration

        player.next();
        player.play();
        player.tick(4000);
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        player.seek(4000);
        assertEquals(3000L, player.getPositionMs()); // Should clamp to track duration

        player.next();
        player.seek(5000);
        assertEquals(4000L, player.getPositionMs()); // Should clamp to track duration
    }

    @Test
    public void testNextPreviousNavigation() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        player.stop();

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        player.stop();

        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        player.stop();

        assertTrue(player.next());
        player.stop();
        assertTrue(player.next());
        player.stop();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume()); // Should clamp to 100

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Should clamp to 0

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        // This is a smoke test to ensure Main.main runs without errors.
        assertNotNull(player);
    }
}