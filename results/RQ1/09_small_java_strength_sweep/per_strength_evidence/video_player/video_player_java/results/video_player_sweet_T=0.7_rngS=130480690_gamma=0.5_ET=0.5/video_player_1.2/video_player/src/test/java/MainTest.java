import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts playback
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause pauses playback
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop stops playback and resets position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Play starts playback
        player.play();

        // Tick advances position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Tick clamps position at duration
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());

        // Position reset on track end
        player.tick(1);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Seek clamps to [0, duration]
        player.play();
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration

        // Next/Previous navigates tracks and resets position
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(2, player.getDurationMs());
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getDurationMs());
        assertFalse(player.previous()); // Cannot go previous from first track
        assertEquals(Main.State.STOPPED, player.getState());

        // Next from last track stops playback
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next()); // Cannot go next from last track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Volume clamps to [0, 100]
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute/unmute toggles effective volume
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}