import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a playlist and add tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Create a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());

        player.tick(500);
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        assertEquals(0L, player.getPositionMs());

        player.seek(750);
        assertEquals(750L, player.getPositionMs());

        player.seek(-100);
        assertEquals(0L, player.getPositionMs());

        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());

        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.next());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without exceptions: " + e.getMessage());
        }
    }
}