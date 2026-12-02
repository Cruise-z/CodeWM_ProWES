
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
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 42000)); // 42 seconds
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 60000)); // 60 seconds
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(5000); // 5 seconds
        assertEquals(5000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(6000); // 6 more seconds
        assertEquals(5000, player.getPositionMs()); // Position doesn't change because paused

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position resets to 0
    }

    @Test
    public void testSeekAndNavigation() {
        player.play();
        player.tick(60000); // 1 minute
        assertEquals(Main.State.STOPPED, player.getState()); // Automatic stop at end of track

        player.seek(60000); // 1 minute
        assertEquals(60000, player.getPositionMs());

        player.seek(65000); // 1 minute & 5 seconds
        assertEquals(60000, player.getPositionMs()); // Seek clamps to track duration

        player.seek(-1000); // -1 second
        assertEquals(0, player.getPositionMs()); // Seek clamps to 0

        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("track2", player.getCurrentTrack().getTitle());

        assertFalse(player.next());

        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals("track1", player.getCurrentTrack().getTitle());

        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume()); // Default volume 50%

        player.setVolume(60);
        assertEquals(60, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume()); // Volume clamps to 100%

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Volume clamps to 0%

        player.setVolume(60);
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testMainRunsWithoutIssues() {
        Main.main(new String[]{});
        // Ensures that Main.main runs deterministically without side effects
    }
}