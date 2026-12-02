import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        player.tick(2000);
        assertEquals(3000, player.getPositionMs());
        assertEquals(3000, player.getDurationMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should be stopped at the end of the track
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(1500);
        player.seek(4000); // Beyond duration
        assertEquals(3000, player.getPositionMs());
        player.seek(-1000); // Below zero
        assertEquals(0, player.getPositionMs());
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertFalse(player.next());
        assertFalse(player.next()); // Already at the last track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(150); // Above max
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Below min
        assertEquals(0, player.getVolume());
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(0, player.getVolume()); // Volume was set to 0 when muting
        player.setVolume(75);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        // This is just a placeholder test to ensure Main.main runs cleanly
        Main.main(new String[]{});
    }
}