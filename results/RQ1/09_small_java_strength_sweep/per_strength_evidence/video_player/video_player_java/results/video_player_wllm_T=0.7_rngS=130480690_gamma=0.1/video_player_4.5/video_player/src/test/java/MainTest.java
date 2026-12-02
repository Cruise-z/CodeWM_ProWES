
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
    public void testSeekAndNavigation() {
        player.seek(6000); // Outside duration bound
        assertEquals(5000L, player.getPositionMs());

        player.seek(2500); // Inside duration bound
        assertEquals(2500L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        assertFalse(player.previous()); // Cannot go previous from first track
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(150); // Outside upper bound
        assertEquals(100, player.getVolume());

        player.setVolume(-15); // Outside lower bound
        assertEquals(0, player.getVolume());

        player.setVolume(50); // Inside valid volume range
        assertEquals(50, player.getVolume());

        player.setVolume(0); // Mute value
        assertEquals(0, player.getVolume());

        player.setVolume(100); // Max volume value
        assertEquals(100, player.getVolume());

        player.mute(); // Mute player
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute(); // Unmute player
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}