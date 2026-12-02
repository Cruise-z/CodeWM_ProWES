import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.MediaTrack track3;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000L);
        track3 = new Main.MediaTrack("t3", "Demo Track 3", 3000L);

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayAndTick() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(600L); // Advance another 600ms, reaching end of track 1
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(100L); // Advance 100ms, track 2 starts
        assertEquals(100L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());
    }

    @Test
    public void testNextAndPrevious() {
        player.play();

        player.tick(2500L); // Play until end of track 2
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(track2, player.getCurrentTrack());

        assertTrue(player.next());
        assertEquals(track3, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(1500L); // Move to middle of track 2
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(1500L, player.getPositionMs());

        player.seek(-1L); // Seek to start of track 2, clamped
        assertEquals(0L, player.getPositionMs());

        player.seek(4000L); // Seek to end of track 3, clamped
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(track3, player.getCurrentTrack());
        assertEquals(3000L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(-1); // Clamps volume to 0
        assertEquals(0, player.getVolume());

        player.setVolume(110); // Clamps volume to 100
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testStopAndRestart() {
        player.play();
        player.tick(1500L); // Move to middle of track 2
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        player.tick(100L); // Ticks have no effect when stopped
        assertEquals(0L, player.getPositionMs());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(1500L, player.getPositionMs()); // Position reset to where it was stopped
    }
}