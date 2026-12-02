import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private MediaTrack track1;
    private MediaTrack track2;
    private MediaTrack track3;
    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        track1 = new MediaTrack("t1", "Demo 1", 1000L);
        track2 = new MediaTrack("t2", "Demo 2", 2000L);
        track3 = new MediaTrack("t3", "Demo 3", 1500L);

        playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Player.State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(Player.State.PAUSED, player.getState());

        player.tick(100L); // Time should not advance when paused
        assertEquals(500L, player.getPositionMs());

        player.resume();
        assertEquals(Player.State.PLAYING, player.getState());

        player.tick(600L); // End of the first track, auto-stop
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testNextPrevious() {
        player.play();
        player.tick(1100L); // Move to the end of the first track
        player.tick(1L);     // Auto-stop at the end of the first track
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());

        assertTrue(player.next());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        assertTrue(player.previous());
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        assertFalse(player.previous()); // Attempting to previous when already at the first track
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        player.tick(500L);

        assertEquals(500L, player.seek(-100L));   // Seeking to below zero should clamp to zero
        assertEquals(500L, player.tick(1L));

        assertEquals(1000L, player.seek(2000L));  // Seeking past the end should clamp to the end
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());       // Initial volume level

        player.setVolume(110);
        assertEquals(100, player.getVolume());      // Clamping to max value (100)

        player.setVolume(-1);
        assertEquals(0, player.getVolume());        // Clamping to min value (0)

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(100);
        player.mute();
        assertEquals(100, player.getVolume());      // Actual volume level is unaffected by muting
        assertEquals(0, player.getEffectiveVolume());   // Effective volume becomes zero when muted
    }
}