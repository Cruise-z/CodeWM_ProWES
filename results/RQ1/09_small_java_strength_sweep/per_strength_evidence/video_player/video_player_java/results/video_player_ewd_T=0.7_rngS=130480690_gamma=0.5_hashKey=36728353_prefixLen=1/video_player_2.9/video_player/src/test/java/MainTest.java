import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        playlist.add(new Main.MediaTrack("t2", "Another Demo", 2000));
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(200);
        assertEquals(200L, player.getPositionMs());
        player.tick(800);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(2000L, player.getDurationMs());
        assertFalse(player.next()); // Reached end of playlist
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000L, player.getPositionMs());
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.PLAYING, player.getState()); // Auto-playing after seek
    }

    @Test
    void testSeekBounds() {
        player.play();
        assertEquals(1000L, player.getDurationMs());
        player.seek(-100L); // Seek below 0
        assertEquals(0L, player.getPositionMs());
        player.tick(200L); // Move forward a bit
        player.seek(2000L); // Seek beyond duration
        assertEquals(1000L, player.getPositionMs());
        assertTrue(player.next()); // Move to next track
        assertEquals(2000L, player.getDurationMs());
        player.seek(3000L); // Seek beyond duration in second track
        assertEquals(2000L, player.getPositionMs());
        assertTrue(player.previous()); // Move back to previous track
        assertEquals(1000L, player.getPositionMs());
        assertEquals(0L, player.getCurrentIndex());
        assertTrue(player.next()); // Move to next track again
        player.tick(2000L); // Finish current track
        assertFalse(player.next()); // Reached end of playlist
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-20);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(30);
        assertFalse(player.isMuted());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}