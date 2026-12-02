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
        assertEquals(1000L, player.getPositionMs()); // Duration of track1
    }

    @Test
    void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // No next track
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // No previous track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume());
        player.setVolume(-20);
        assertEquals(0, player.getVolume());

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
    void testDemoMain() {
        Main.main(new String[]{});
        assertTrue(true); // Ensure that the demo main does not throw exceptions and returns cleanly
    }
}