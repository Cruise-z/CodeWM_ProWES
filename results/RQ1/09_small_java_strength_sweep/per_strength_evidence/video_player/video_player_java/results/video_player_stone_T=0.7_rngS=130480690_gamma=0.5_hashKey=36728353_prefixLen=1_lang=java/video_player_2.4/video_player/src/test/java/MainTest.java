import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000L));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000L));
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(State.STOPPED, player.getState());

        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.pause();
        assertEquals(State.PAUSED, player.getState());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());

        player.tick(600L); // Should stop at the end of the track
        assertEquals(1000L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.tick(300L);

        assertEquals(300L, player.seek(200L)); // Seek backward
        assertEquals(200L, player.getPositionMs());

        assertEquals(200L, player.seek(1200L)); // Seek beyond duration
        assertEquals(1000L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState()); // Should be stopped at the end
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous()); // Already at the first track

        assertTrue(player.next()); // Move to the second track
        assertEquals(1, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());
        assertEquals("t2", player.getCurrentTrack().getId());

        assertFalse(player.next()); // Already at the last track

        assertTrue(player.previous()); // Move back to the first track
        assertEquals(0, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());
        assertEquals("t1", player.getCurrentTrack().getId());

        assertFalse(player.previous()); // Already at the first track again
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(50, player.getVolume()); // Default volume
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Volume above max
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Volume below min
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0 when muted

        player.setVolume(30);
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}