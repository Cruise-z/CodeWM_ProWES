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
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(300L);
        assertEquals(300L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertTrue(player.tick(800L) >= 0);
        assertEquals(0L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.tick(2500L) >= 0);
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
    }

    @Test
    void testSeekBounds() {
        player.play();
        player.tick(300L);
        assertEquals(300L, player.getPositionMs());
        player.seek(2000L); // beyond track bounds
        assertEquals(1000L, player.getPositionMs()); // should clamp to track duration
        player.seek(-1L); // before 0
        assertEquals(0L, player.getPositionMs()); // should clamp to 0
    }

    @Test
    void testNavigationBounds() {
        assertTrue(player.next()); // Move to track 1
        assertTrue(player.tick(2500L) >= 0);
        assertFalse(player.next()); // Reached end of playlist
        assertTrue(player.tick(2500L) >= 0);
        assertFalse(player.next()); // No effect
        assertEquals(2, player.getCurrentIndex());
        assertTrue(player.previous()); // Move to track 0
        assertTrue(player.tick(2500L) >= 0);
        assertTrue(player.previous()); // Reached start of playlist
        assertFalse(player.previous()); // No effect
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.tick(2500L) >= 0);
    }

    @Test
    void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());
        player.setVolume(80);
        assertEquals(80, player.getVolume());
        assertEquals(80, player.getEffectiveVolume());
        assertFalse(player.isMuted());
        player.setVolume(200);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.setVolume(75);
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(25);
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());
    }
}