
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testRuntimeWiring() {
        player.play();
        player.tick(2000);
        player.pause();
        player.tick(1000);
        player.stop();
        
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlaybackStateMachine() {
        player.play();
        player.tick(6000); // Long time to ensure passing the first track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }

    @Test
    public void testSeekAndNavigation() {
        player.seek(3000);
        assertEquals(3000L, player.getPositionMs());

        player.seek(6000); // Beyond duration
        assertEquals(5000L, player.getPositionMs());

        player.seek(-1000); // Below zero
        assertEquals(0L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go previous from first track
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.next());
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(100);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}