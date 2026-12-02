import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);
        player = new Player(playlist);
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
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTick() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600); // Should hit the end of track1
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex()); // Should have moved to track2
    }

    @Test
    public void testSeek() {
        player.play();
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        assertEquals(500, player.seek(500));
        assertEquals(500, player.getPositionMs());

        assertEquals(1000, player.seek(2000)); // Clamps to duration
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertEquals(0, player.seek(-1)); // Clamps to 0
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNextPrevious() {
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(1500, player.getDurationMs());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Bounds checking
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertTrue(player.next()); // Should stop since at the end of playlist
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1500, player.getDurationMs());
        assertEquals(1500, player.getPositionMs());
    }

    @Test
    public void testVolumeMute() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}