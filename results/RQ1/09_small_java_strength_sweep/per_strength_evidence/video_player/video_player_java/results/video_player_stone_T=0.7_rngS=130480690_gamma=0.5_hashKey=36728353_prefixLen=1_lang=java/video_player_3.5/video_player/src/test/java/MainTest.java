import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "DemoTrack1", 1000L);
        track2 = new Main.MediaTrack("t2", "DemoTrack2", 2000L);
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseAndStop() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        player.tick(300L);
        assertEquals(800L, player.getPositionMs());
        player.tick(300L);
        assertEquals(0L, player.getPositionMs()); // Reached end of track 1, auto stopped
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekBounds() {
        player.play();
        player.tick(200L);

        assertEquals(200L, player.seek(800L));
        assertEquals(800L, player.getPositionMs());
        assertEquals(200L, player.getCurrentTrack().getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Reached end of track 1, auto stopped

        assertEquals(0L, player.seek(-100L));
        assertEquals(0L, player.getPositionMs());
        assertEquals(200L, player.getCurrentTrack().getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Reached beginning of track 1, auto stopped
    }

    @Test
    void testNavigationBounds() {
        assertFalse(player.previous());
        assertTrue(player.next()); // Move to track 2
        assertTrue(player.previous()); // Move back to track 1
        assertFalse(player.previous());
        assertTrue(player.next()); // Move to track 2
        assertFalse(player.next()); // Already at the last track
    }

    @Test
    void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Initial volume
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30);
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}