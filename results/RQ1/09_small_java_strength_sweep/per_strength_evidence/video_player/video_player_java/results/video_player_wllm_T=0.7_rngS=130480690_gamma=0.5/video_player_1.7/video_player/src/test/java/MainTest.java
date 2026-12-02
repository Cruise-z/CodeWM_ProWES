import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(500);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after reaching the end of the track
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
        assertThrows(IllegalArgumentException.class, () -> player.seek(-100));
        assertThrows(IllegalArgumentException.class, () -> player.seek(2000));
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex()); // Should remain at the last track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex()); // Should remain at the first track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(0);
        assertEquals(0, player.getVolume());
        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertThrows(IllegalArgumentException.class, () -> player.setVolume(-10));
        assertThrows(IllegalArgumentException.class, () -> player.setVolume(110));
    }

    @Test
    public void testMuteUnmute() {
        player.setVolume(50);
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}