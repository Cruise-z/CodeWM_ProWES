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
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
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
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testTick() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(600);
        assertEquals(0L, player.getPositionMs()); // Should auto-stop and reset position at end of track
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.next()); // Move to next track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(2000L, player.getDurationMs());
        player.tick(2000);
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.next()); // No next track
    }

    @Test
    void testSeek() {
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
        player.seek(1500);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
    }

    @Test
    void testNavigation() {
        assertFalse(player.previous());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertFalse(player.next());
        assertFalse(player.next()); // No next track
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    void testMainEntry() {
        Main.main(new String[]{});
        // No exception or error should be thrown
    }
}