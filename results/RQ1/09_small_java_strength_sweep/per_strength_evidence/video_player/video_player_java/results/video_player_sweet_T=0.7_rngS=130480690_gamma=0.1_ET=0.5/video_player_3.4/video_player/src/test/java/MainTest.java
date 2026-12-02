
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
        // Initialize playlist with media tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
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
        assertEquals(0, player.getPositionMs());
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(1500);
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        assertEquals(Main.State.STOPPED, player.getState());
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // Cannot go previous from index 0
        assertFalse(player.next()); // Cannot go next from last index
    }

    @Test
    public void testVolumeAndMuteControl() {
        assertEquals(50, player.getVolume());
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());
        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}