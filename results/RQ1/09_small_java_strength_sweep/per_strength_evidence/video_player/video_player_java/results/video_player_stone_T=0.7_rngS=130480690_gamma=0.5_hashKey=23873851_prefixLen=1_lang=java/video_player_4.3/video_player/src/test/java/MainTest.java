import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state check
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());

        // Play
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs()); // Position doesn't change

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekClampBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("1", "Demo Track 1", 2000);
        playlist.add(track);
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek out of upper bounds
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs());

        // Seek out of lower bounds
        player.seek(-500);
        assertEquals(0L, player.getPositionMs());

        // Valid seek
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Demo Track 1", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Demo Track 2", 3000);
        playlist.add(track1);
        playlist.add(track2);
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Initial track
        assertEquals(track1, player.getCurrentTrack());

        // Next track
        player.next();
        assertEquals(track2, player.getCurrentTrack());

        // Previous track
        player.previous();
        assertEquals(track1, player.getCurrentTrack());

        // Try to go previous when already on first track
        player.previous();
        assertEquals(track1, player.getCurrentTrack());

        // Try to go next when already on last track
        player.next();
        player.next();
        assertEquals(track2, player.getCurrentTrack());

        // Position resets to 0 when navigating
        player.next();
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track = new Main.MediaTrack("1", "Demo Track 1", 2000);
        playlist.add(track);
        Main.Player player = new Main.Player(playlist);
        player.play();

        // Initial volume and mute check
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Change volume while muted
        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());

        // Change volume while not muted
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Clamp volume out of upper bounds
        player.setVolume(101);
        assertEquals(50, player.getVolume());

        // Clamp volume out of lower bounds
        player.setVolume(-1);
        assertEquals(50, player.getVolume());

    }

    @Test
    public void testMainEntryDemo() {
        // This is a headless deterministic test of the main entrypoint
        Main.main(new String[]{});
        // No assertions needed as main() is supposed to run cleanly without errors
    }
}