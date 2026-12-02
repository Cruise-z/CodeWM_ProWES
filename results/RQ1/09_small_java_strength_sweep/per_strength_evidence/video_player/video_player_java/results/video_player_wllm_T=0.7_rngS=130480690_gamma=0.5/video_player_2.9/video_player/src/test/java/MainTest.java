import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));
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
    }

    @Test
    void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        player.tick(1500);
        assertEquals(2000L, player.getPositionMs()); // Reached end of first track
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.next());
        player.play();
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekBoundsClamping() {
        player.play();
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        player.seek(2500); // Seek past track duration should clamp to max
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.seek(-1); // Seek negative should clamp to zero
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testNavigationBoundsClamping() {
        player.play();

        assertFalse(player.previous()); // Cannot go previous at first track
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Cannot go next beyond last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(150); // Clamps to max
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Clamps to min
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
    }
}