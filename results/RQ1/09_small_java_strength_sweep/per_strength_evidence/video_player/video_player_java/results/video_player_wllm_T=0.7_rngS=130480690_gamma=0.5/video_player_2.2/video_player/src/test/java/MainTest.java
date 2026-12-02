import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000));
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.pause();
        assertEquals(State.PAUSED, player.getState());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(600);
        assertEquals(1000L, player.getPositionMs()); // Reached end of the track
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        assertEquals(0L, player.seek(-100)); // Clamped to 0
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.seek(2000)); // Clamped to 1000
        assertEquals(1000L, player.getPositionMs());
        assertEquals(500L, player.seek(500)); // Valid seek
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNavigationNextPrevious() {
        player.next();
        assertTrue(player.next()); // Move to second track
        assertFalse(player.next()); // No next track
        assertEquals(2000L, player.getDurationMs());
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertTrue(player.previous()); // Move back to first track
        assertFalse(player.previous()); // No previous track
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}