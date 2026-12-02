import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "DemoTrack1", 1000);
        track2 = new Main.MediaTrack("t2", "DemoTrack2", 2000);
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        assertEquals(50, player.getVolume());
    }

    @Test
    void testTick() {
        player.play();
        player.tick(300);
        assertEquals(300L, player.getPositionMs());
        player.tick(800);
        assertEquals(1000L, player.getPositionMs()); // Reached end of track 1
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.next()); // Move to track 2
        assertEquals(2000L, player.getDurationMs());
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs()); // Reached end of track 2
    }

    @Test
    void testSeekBounds() {
        player.play();
        player.tick(300);
        assertEquals(300L, player.getPositionMs());
        player.seek(200);
        assertEquals(200L, player.getPositionMs());
        player.tick(900);
        assertEquals(2000L, player.getPositionMs()); // Reached end of track 1
        assertFalse(player.isMuted());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        player.setVolume(200);
        fail("Setting volume to 200 should have failed.");
    } catch (IllegalArgumentException e) {
        assertTrue(e.getMessage().contains("Volume must be between 0 and 100."));
    }

    try {
        player.setVolume(-10);
        fail("Setting volume to -10 should have failed.");
    } catch (IllegalArgumentException e) {
        assertTrue(e.getMessage().contains("Volume must be between 0 and 100."));
    }

    @Test
    void testNavigationBounds() {
        assertFalse(player.previous());
        assertTrue(player.next());
        assertFalse(player.next());
        assertTrue(player.previous());
        assertFalse(player.previous());
        assertTrue(player.isMuted());
        player.unmute();
        assertFalse(player.isMuted());
        assertTrue(player.next()); // Move to track 2
        assertFalse(player.isMuted());
        assertTrue(player.previous()); // Move to track 1
        assertFalse(player.isMuted());
        assertFalse(player.isMuted());
        assertTrue(player.next()); // Move to track 2 again
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(30);
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
        player.setVolume(90);
        assertFalse(player.isMuted());
        assertEquals(90, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(90, player.getEffectiveVolume());
        try {
            player.setVolume(200);
            fail("Setting volume to 200 should have failed.");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Volume must be between 0 and 100."));
        }
        try {
            player.setVolume(-10);
            fail("Setting volume to -10 should have failed.");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Volume must be between 0 and 100."));
        }
    }
}