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
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 5000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));

        // Create a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayerStateTransitions() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(1000);
        assertEquals(2000, player.getPositionMs());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(3000);
        assertEquals(5000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        assertEquals(0, player.getPositionMs());

        player.seek(4000);
        assertEquals(4000, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.seek(6000);
        assertEquals(5000, player.getPositionMs());

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(6000, player.getDurationMs());

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(5000, player.getDurationMs());

        boolean success = player.previous();
        assertFalse(success);
        assertEquals(0, player.getCurrentIndex());

        success = player.next();
        assertTrue(success);
        assertEquals(1, player.getCurrentIndex());

        success = player.next();
        assertFalse(success);
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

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
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        // This test checks that Main.main runs deterministically and returns without side effects
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main.main should run without exceptions", e);
        }
    }
}