import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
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
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        player.play();
        assertEquals(0L, player.getPositionMs());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(1500);
        assertEquals(2000L, player.getPositionMs()); // Reached track end
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        player.play();

        // Seek within bounds
        player.seek(1000);
        assertEquals(1000L, player.getPositionMs());

        // Seek past bounds
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs()); // Clamped to track duration

        // Seek negative
        player.seek(-100);
        assertEquals(0L, player.getPositionMs()); // Clamped to 0
    }

    @Test
    public void testNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);

        player.next();
        assertEquals(0, player.getCurrentIndex()); // Stay on track 0 since at initial state

        player.play();
        player.next();
        assertEquals(1, player.getCurrentIndex()); // Move to track 1
        assertEquals(0L, player.getPositionMs()); // Position reset on track change

        player.previous();
        assertEquals(0, player.getCurrentIndex()); // Move back to track 0
        assertEquals(0L, player.getPositionMs()); // Position reset on track change

        player.previous();
        assertEquals(0, player.getCurrentIndex()); // Stay on track 0 since at boundary
        assertEquals(Main.State.STOPPED, player.getState()); // State reset on track change
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial volume is 50
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Set volume out of upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume out of lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume after unmute
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());

        // Mute again
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
    }
}