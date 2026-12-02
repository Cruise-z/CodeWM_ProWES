import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayAndPause() {
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.pause();
        assertEquals(Main.Player.State.PAUSED, player.getState());
    }

    @Test
    public void testStop() {
        player.play();
        player.tick(500);
        player.stop();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickEndOfTrack() {
        player.play();
        player.tick(player.getDurationMs() + 1);
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(player.getDurationMs(), player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        assertThrows(IllegalArgumentException.class, () -> player.seek(-1));
        assertThrows(IllegalArgumentException.class, () -> player.seek(1100));
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testNavigationNextPrevious() {
        player.play();
        player.tick(500);
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.previous();
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        player.stop();
        player.previous();
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(-1);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[0]);
        // This test is primarily for ensuring that the main method runs without exceptions.
        // Since the main method does not return a result or alter global state visible to this test,
        // we rely on the absence of exceptions as the primary validation.
    }

    private boolean assertTrue(boolean condition) {
        return assertEquals(true, condition);
    }

    private boolean assertFalse(boolean condition) {
        return assertEquals(false, condition);
    }
}