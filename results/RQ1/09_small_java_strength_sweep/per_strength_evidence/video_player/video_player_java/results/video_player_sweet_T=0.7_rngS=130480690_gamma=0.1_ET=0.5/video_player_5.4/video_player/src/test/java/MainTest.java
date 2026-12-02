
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
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 4000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 6000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(2000);
        assertEquals(2000, player.getPositionMs()); // Position doesn't change because paused
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        assertEquals(0, player.getCurrentIndex());
        long seekPosition = player.seek(3000);
        assertEquals(3000, seekPosition);
        assertEquals(3000, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next()); // Cannot go next as we are at the end
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Cannot go previous as we are at the start
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        player.setVolume(150); // Clamped to 100
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Clamped to 0
        assertEquals(0, player.getVolume());

        player.setVolume(60);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testBoundaryConditions() {
        player.play();
        long seekBeforeStart = player.seek(-1000);
        assertEquals(0, seekBeforeStart);
        assertEquals(0, player.getPositionMs());

        long seekToEnd = player.seek(6000);
        assertEquals(6000, seekToEnd);
        assertEquals(6000, player.getPositionMs());

        player.tick(1); // Would cause auto stop because position surpasses duration
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }
}