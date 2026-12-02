import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("track1", "Song One", 1000);
        track2 = new Main.MediaTrack("track2", "Song Two", 1500);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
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
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(500);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getPositionMs());

        player.seek(1200); // Should clamp to 1000
        assertEquals(1000, player.getPositionMs());

        player.seek(-100); // Should clamp to 0
        assertEquals(0, player.getPositionMs());

        player.seek(500); // Should be 500
        assertEquals(500, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Should fail, at last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Should fail, at first track
        assertEquals(0, player.getCurrentIndex());

        assertEquals(1000, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeMuteControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Should clamp to 100
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Should clamp to 0
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30); // Should be 30
        assertEquals(30, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
    }

    @Test
    public void testMainDemoWiring() {
        Main.main(new String[]{});
    }
}