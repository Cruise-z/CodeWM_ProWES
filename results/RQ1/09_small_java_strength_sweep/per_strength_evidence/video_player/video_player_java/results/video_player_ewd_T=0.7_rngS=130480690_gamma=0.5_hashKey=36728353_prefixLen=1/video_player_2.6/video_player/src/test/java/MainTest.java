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
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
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
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(300);
        assertEquals(800L, player.getPositionMs());
        player.tick(300);
        assertEquals(0L, player.getPositionMs()); // Reached end of track, auto stopped
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekWithinBounds() {
        player.play();
        player.tick(300);
        player.seek(700);
        assertEquals(700L, player.getPositionMs());
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Clamped to duration of track1
        player.tick(1); // Move to track2
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs()); // Clamped to duration of track2
    }

    @Test
    void testNavigationBounds() {
        assertTrue(player.next()); // Move to track2
        assertFalse(player.next()); // Already at last track
        assertTrue(player.previous()); // Move to track1
        assertFalse(player.previous()); // Already at first track
    }

    @Test
    void testVolumeAndMute() {
        assertEquals(50, player.getVolume()); // Default volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(120);
        assertEquals(100, player.getVolume()); // Clamped to max volume
        player.setVolume(-20);
        assertEquals(0, player.getVolume()); // Clamped to min volume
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