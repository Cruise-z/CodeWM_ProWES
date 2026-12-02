import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000L);
        playlist.add(track1);
        playlist.add(track2);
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
    public void testTickProgression() {
        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        player.tick(600L); // should stop at 1000L due to end of track
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getCurrentIndex());
        player.tick(500L); // should stay stopped at 0L, index 0
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        player.play();
        player.seek(-100L); // should clamp to 0L
        assertEquals(0L, player.getPositionMs());
        player.tick(1200L); // move to end of track and stop
        player.seek(2500L); // should clamp to end of track and stop
        assertEquals(2000L, player.getPositionMs());
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
        player.tick(100L); // should stay stopped at 0L, index 0
        assertEquals(2000L, player.getPositionMs());
        assertEquals(1L, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next()); // move to track 2
        assertEquals(2000L, player.getDurationMs());
        assertFalse(player.next()); // can't move to track 3
        assertEquals(2000L, player.getPositionMs());
        assertTrue(player.previous()); // move to track 1
        assertFalse(player.previous()); // can't move to track 0
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(200);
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

    @Test
    public void testWiring() {
        Main.main(new String[]{});
        assertTrue(true); // Ensure that the demo wiring runs cleanly without errors
    }
}