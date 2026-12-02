import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTick() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeek() {
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(2000);
        assertEquals(1000, player.getPositionMs()); // Clamped to track duration

        player.seek(-100);
        assertEquals(0, player.getPositionMs()); // Clamped to 0
    }

    @Test
    public void testNavigation() {
        player.next();
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Out of bounds
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        player.tick(1100);
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.next());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next()); // Out of bounds
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}