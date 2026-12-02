import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private MediaTrack track1;
    private MediaTrack track2;
    private Player player;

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
    public void testMainDemo() {
        player.play();
        player.tick(500);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testStateTransitions() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(0, player.seek(-100)); // Clamped to 0
        assertEquals(0, player.getPositionMs());
        assertEquals(1000, player.seek(2000)); // Clamped to duration
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.next();
        assertEquals(track2, player.getCurrentTrack());
        player.next();
        assertFalse(player.next()); // No next track, should stop
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(track1, player.getCurrentTrack());
        player.previous();
        assertFalse(player.previous()); // No previous track, should stop
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150); // Clamped to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamped to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}