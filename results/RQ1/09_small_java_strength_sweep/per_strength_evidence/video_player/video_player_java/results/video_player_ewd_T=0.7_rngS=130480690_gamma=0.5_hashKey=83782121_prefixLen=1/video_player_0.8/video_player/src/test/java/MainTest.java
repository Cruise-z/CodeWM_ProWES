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
        track1 = new Main.MediaTrack("1", "Song 1", 30000);
        track2 = new Main.MediaTrack("2", "Song 2", 45000);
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
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(10000);
        assertEquals(10000, player.getPositionMs());
        player.tick(25000);
        assertEquals(30000, player.getPositionMs()); // Should clamp to track duration
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(20000);
        assertEquals(20000, player.getPositionMs());
        player.seek(-1000); // Should clamp to 0
        assertEquals(0, player.getPositionMs());
        player.seek(50000); // Should clamp to track duration
        assertEquals(30000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.next()); // At last track, cannot go next
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // At first track, cannot go previous
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(-10); // Should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110); // Should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}