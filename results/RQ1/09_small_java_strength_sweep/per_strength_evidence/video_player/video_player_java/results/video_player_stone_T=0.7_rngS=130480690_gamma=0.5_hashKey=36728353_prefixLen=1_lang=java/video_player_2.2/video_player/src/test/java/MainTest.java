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

        player.tick(300L);
        assertEquals(800L, player.getPositionMs());

        player.tick(300L); // Should stop at 1000ms
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        player.seek(2000L); // Duration of the current track
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertFalse(player.next()); // Already at the last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertFalse(player.previous()); // Already at the first track
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(120); // Volume out of bounds
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Volume out of bounds
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainMethod() {
        Main.main(new String[0]); // Ensure no exceptions and returns cleanly
    }

    private static class MediaTrack extends Main.MediaTrack {
        public MediaTrack(String id, String title, long durationMs) {
            super(id, title, durationMs);
        }
    }

    private static class Playlist extends Main.Playlist {
        public Playlist() {
            super();
        }
    }

    private static class Player extends Main.Player {
        public Player(Playlist playlist) {
            super(playlist);
        }
    }

    private static enum State implements Main.State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}