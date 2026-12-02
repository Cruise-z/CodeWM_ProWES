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

        // Pause stops playback
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop resets everything
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        player.play();
        assertEquals(0L, player.getPositionMs());

        // Tick advances position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Tick past duration stops playback
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        player.play();

        // Seek within bounds
        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        // Seek beyond bounds clamps to duration
        player.seek(2000);
        assertEquals(1000L, player.getPositionMs());

        // Next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Navigate beyond bounds stops playback
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Volume clamps to [0..100]
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume()); // Volume was set to 0 in the last clamp test
        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());
    }
}