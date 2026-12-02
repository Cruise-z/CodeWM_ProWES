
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
        player.tick(6000); // Long time to ensure passing to next track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        player.seek(6000); // Outside duration bounds
        assertEquals(5000L, player.getPositionMs());

        player.seek(2000);
        assertEquals(2000L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.next()); // Cannot go beyond last track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.previous()); // Cannot go below first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(150); // Outside valid volume bounds
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Outside valid volume bounds
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}