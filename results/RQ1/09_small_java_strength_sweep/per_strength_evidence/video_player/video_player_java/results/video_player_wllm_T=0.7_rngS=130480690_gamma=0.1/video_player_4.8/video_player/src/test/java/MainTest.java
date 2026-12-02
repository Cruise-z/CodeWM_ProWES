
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
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(1000);
        assertEquals(2000, player.getPositionMs()); // Should remain same after pause
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.seek(6000);
        assertEquals(5000, player.getPositionMs()); // Clamped to track duration

        player.seek(-1000);
        assertEquals(0, player.getPositionMs()); // Clamped to start
    }

    @Test
    public void testNavigation() {
        player.play();
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Sample Track 2", player.getCurrentTrack().getTitle());

        assertFalse(player.next()); // Cannot go past last track
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("Sample Track 1", player.getCurrentTrack().getTitle());

        assertFalse(player.previous()); // Cannot go before first track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(150); // Outside valid range, clamped to 100
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Outside valid range, clamped to 0
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testFullCycle() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(6000); // Progress to track end
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        player.setVolume(60);
        player.mute();

        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(60, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(0, player.getPositionMs());
        assertEquals("Sample Track 2", player.getCurrentTrack().getTitle());

        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        player.pause();
        player.tick(1000); // Progression should remain paused
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(2000, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());

        player.setVolume(80);
        player.mute();

        assertFalse(player.next()); // Cannot go past last track
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go before first track
        assertEquals(Main.State.STOPPED, player.getState());

        player.setVolume(60);
        player.unmute();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());
    }
}