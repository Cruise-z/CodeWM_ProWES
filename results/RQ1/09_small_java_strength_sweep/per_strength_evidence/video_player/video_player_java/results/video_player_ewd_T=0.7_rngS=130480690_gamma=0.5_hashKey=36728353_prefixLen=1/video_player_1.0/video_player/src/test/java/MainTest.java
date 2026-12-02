import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlaybackStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs()); // Position should not change in paused state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2500);
        assertEquals(3000, player.getPositionMs()); // Position clamped at duration
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end of track
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        player.tick(1000);
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());
        player.seek(-1000);
        assertEquals(0, player.getPositionMs()); // Clamped to 0
        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Clamped to duration
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Clamped to 100
        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamped to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without exceptions and return cleanly.");
        }
    }
}