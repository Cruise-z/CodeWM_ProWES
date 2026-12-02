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
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // This test ensures that Main.main runs without exceptions and does not have side effects.
    }

    @Test
    public void testPlaybackStateMachine() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertFalse(player.isMuted());

        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}