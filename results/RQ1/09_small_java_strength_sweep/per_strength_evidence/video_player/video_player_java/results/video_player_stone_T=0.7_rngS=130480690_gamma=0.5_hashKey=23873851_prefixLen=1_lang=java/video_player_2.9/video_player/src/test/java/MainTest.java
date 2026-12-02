import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 3000));
        playlist.add(new Main.MediaTrack("track2", "Track Two", 2500));

        // Initialize the player with the playlist
        player = new Main.Player(playlist);

        // Initialize the deterministic clock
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
    public void testTickDrivenProgression() {
        player.play();
        clock.advance(500);
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        clock.advance(2500);
        player.tick(2500);
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end-of-track
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        player.seek(4000);
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(2500, player.getDurationMs());

        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(3000, player.getDurationMs());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}