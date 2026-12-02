import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 1500));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());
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
    public void testTickDrivenProgression() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // Should be clamped to duration
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped after reaching end of track
    }

    @Test
    public void testSeekAndNavigationBounds() {
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(2000); // Seeking beyond duration
        assertEquals(1000, player.getPositionMs()); // Should be clamped to duration

        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(1500, player.getDurationMs());

        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000, player.getDurationMs());

        assertFalse(player.previous()); // No previous track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(-10); // Volume below minimum
        assertEquals(0, player.getVolume());
        player.setVolume(110); // Volume above maximum
        assertEquals(100, player.getVolume());

        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainMethod() {
        Main.main(new String[0]); // Should run without exceptions
    }
}