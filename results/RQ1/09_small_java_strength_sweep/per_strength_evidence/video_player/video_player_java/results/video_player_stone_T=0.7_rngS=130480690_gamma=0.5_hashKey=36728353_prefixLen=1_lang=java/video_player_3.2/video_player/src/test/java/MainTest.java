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
        track1 = new Main.MediaTrack("t1", "DemoTrack1", 1000);
        track2 = new Main.MediaTrack("t2", "DemoTrack2", 2000);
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
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(250);
        assertEquals(250L, player.getPositionMs());
        player.tick(750);
        assertEquals(1000L, player.getPositionMs()); // Reached end of track1
        assertEquals(2L, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs()); // Auto-stop after track change
    }

    @Test
    void testSeekBounds() {
        player.play();
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        player.tick(250);
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track1's duration
    }

    @Test
    void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // Reached end of playlist
        assertEquals(2, player.getCurrentIndex());
        assertFalse(player.previous()); // Already at start of playlist
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next()); // Move to track2
    }

    @Test
    void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Volume clamp to max
        player.setVolume(-20);
        assertEquals(0, player.getVolume()); // Volume clamp to min
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}