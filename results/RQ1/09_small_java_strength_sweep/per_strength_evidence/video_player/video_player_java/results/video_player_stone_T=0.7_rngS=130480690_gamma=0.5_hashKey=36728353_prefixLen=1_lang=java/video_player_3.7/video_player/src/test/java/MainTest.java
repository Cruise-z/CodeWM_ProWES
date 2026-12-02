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
        player.tick(300L); // Reach end of track1
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stop after track ends
    }

    @Test
    void testSeekBounds() {
        player.play();
        player.seek(-100L); // Seek below 0
        assertEquals(0L, player.getPositionMs());
        player.tick(2000L); // Move to track2
        player.seek(3000L); // Seek beyond duration of track2
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stop after seek
    }

    @Test
    void testNavigationBounds() {
        assertTrue(player.next()); // Move to track2
        assertFalse(player.next()); // Already at the last track
        assertTrue(player.previous()); // Move to track1
        assertFalse(player.previous()); // Already at the first track
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    void testMainEntryPoint() {
        Main.main(new String[0]);
        // No assertion needed, main() should run without errors
    }
}