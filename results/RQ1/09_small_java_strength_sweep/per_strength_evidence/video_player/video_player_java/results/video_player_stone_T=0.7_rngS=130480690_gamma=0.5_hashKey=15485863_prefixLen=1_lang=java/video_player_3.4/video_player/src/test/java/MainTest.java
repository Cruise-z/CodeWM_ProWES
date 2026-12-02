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
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000L);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500L); // Time should not advance while paused
        assertEquals(500L, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.seek(1500L); // Valid seek
        assertEquals(1500L, player.getPositionMs());

        assertThrows(IllegalArgumentException.class, () -> player.seek(-1L)); // Out of lower bound
        assertThrows(IllegalArgumentException.class, () -> player.seek(2001L)); // Out of upper bound

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        assertThrows(IllegalArgumentException.class, () -> player.setVolume(-1));
        assertThrows(IllegalArgumentException.class, () -> player.setVolume(101));

        player.setVolume(100);
        assertEquals(100, player.getVolume());

        player.setVolume(0);
        assertEquals(0, player.getVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(100);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(100, player.getEffectiveVolume());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[0]); // Just check that it runs without exceptions
    }
}