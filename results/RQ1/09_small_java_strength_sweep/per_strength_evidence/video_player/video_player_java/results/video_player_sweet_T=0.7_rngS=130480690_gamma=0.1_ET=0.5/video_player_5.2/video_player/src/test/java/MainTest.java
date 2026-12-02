
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize playlist with media tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 4000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 6000));

        // Initialize player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStopStateMachine() {
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.tick(2000);
        assertEquals(2000, player.getPositionMs()); // Position should not change because it's paused

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs()); // Position reset to 0 on stop
    }

    @Test
    public void testSeekFunctionality() {
        player.play();
        player.tick(1000);

        player.seek(3000);
        assertEquals(3000, player.getPositionMs());

        player.seek(-1000); // Attempt to seek before start
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Attempt to seek beyond end
        assertEquals(4000, player.getPositionMs()); // Should clamp to track duration
    }

    @Test
    public void testNextPreviousNavigation() {
        player.play();
        assertTrue(player.next());

        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        assertTrue(player.previous());

        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.previous()); // Cannot go previous from first track

        player.seek(6000);
        player.tick(6000);
        assertTrue(player.next());

        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        assertFalse(player.next()); // Cannot go next from last track
    }

    @Test
    public void testVolumeAndMuteControl() {
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(-10); // Volume below allowed range
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(150); // Volume above allowed range
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}