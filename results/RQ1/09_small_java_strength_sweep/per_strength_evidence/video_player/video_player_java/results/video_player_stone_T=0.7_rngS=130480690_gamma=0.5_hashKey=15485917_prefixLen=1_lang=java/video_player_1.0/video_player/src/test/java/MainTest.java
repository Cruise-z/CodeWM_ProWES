import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testMain() {
        Main.main(new String[]{});
        // This test case ensures that Main.main runs without exceptions and returns cleanly
    }

    @Test
    public void testPlaybackStateMachine() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(1000, player.getDurationMs());

        player.tick(600); // This should stop the player at the end of the track
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        player.tick(-100); // Negative delta should not change position
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(1500); // Clamps to duration
        assertEquals(1000, player.getPositionMs());

        player.seek(-100); // Clamps to 0
        assertEquals(0, player.getPositionMs());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go previous from the first track
        assertFalse(player.next()); // Cannot go next from the last track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamps to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}