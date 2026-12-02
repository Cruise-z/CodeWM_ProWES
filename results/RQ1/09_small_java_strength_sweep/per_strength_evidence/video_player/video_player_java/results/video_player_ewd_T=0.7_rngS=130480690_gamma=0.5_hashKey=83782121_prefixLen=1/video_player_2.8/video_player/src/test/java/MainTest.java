import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    void setUp() {
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Song One", 1000);
        MediaTrack track2 = new MediaTrack("2", "Song Two", 1500);

        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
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
    void testTickProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600); // Should stop at the end of Song One
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekAndNavigationBounds() {
        player.play();
        assertEquals(1000, player.getDurationMs());

        // Seeking within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seeking below lower bound
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Seeking above upper bound
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(1500, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        // Attempt to previous at first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Attempt to next at last track
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());

        // Stop after navigation
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(150); // Clamped to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-50); // Clamped to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    void testMainDemo() {
        Main.main(new String[0]); // Just ensure the main demo runs without exceptions
    }
}