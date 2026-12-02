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
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        player = new Main.Player(playlist);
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
        player.tick(clock.now());
        assertEquals(500, player.getPositionMs());
        clock.advance(500);
        player.tick(clock.now());
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeek() {
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(2000); // Beyond duration, should clamp to duration
        assertEquals(1000, player.getPositionMs());
        player.seek(-100); // Negative, should clamp to 0
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNavigation() {
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // Should return false as we're at the start
        player.next();
        player.next();
        assertFalse(player.next()); // Should return false as we're at the end
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(110); // Above max, should clamp to 100
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // Below min, should clamp to 0
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0 earlier
    }
}