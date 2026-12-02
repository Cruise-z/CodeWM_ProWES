import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Main.Playlist playlist;
    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize Playlist with MediaTracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "First Track", 2000));
        playlist.add(new Main.MediaTrack("track2", "Second Track", 3000));

        // Initialize Player with Playlist
        player = new Main.Player(playlist);

        // Initialize DeterministicClock
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        player.play();
        clock.advance(500);
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        clock.advance(500);
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        clock.advance(500);
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        clock.advance(500);
        player.tick(2500);
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        player.play();
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        player.stop();
        assertFalse(player.next());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        player.stop();
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(200);
        assertEquals(100, player.getVolume());

        player.setVolume(-50);
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        // This test ensures the main method runs without errors.
    }
}