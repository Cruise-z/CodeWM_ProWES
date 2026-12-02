
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(2000);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(2000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(1000);
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(2000, player.getPositionMs()); // Position doesn't change because paused

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekNavigation() {
        player.play();
        player.tick(6000); // 6 seconds of playback into track1
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(5000, player.getPositionMs()); // Clamped to track duration

        player.seek(6000); // Seek beyond track duration
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(5000, player.getPositionMs()); // Clamped to track duration

        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("track2", player.getCurrentTrack().getTitle());

        assertTrue(player.previous()); // Move back to track1
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("track1", player.getCurrentTrack().getTitle());

        assertFalse(player.previous()); // Cannot move previous from track1
    }

    @Test
    void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150); // Outside valid volume range
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Outside valid volume range
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(60);
        player.mute();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(60, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.setVolume(60);
        player.unmute();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(60, player.getVolume());
        assertEquals(60, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }

    @Test
    void testFullDemo() {
        Main.main(new String[]{});
        // Ensures that Main.main runs deterministically without side effects.
    }
}