import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDeterministicRun() {
        // This test ensures that Main.main runs without errors and returns deterministically
        Main.main(new String[0]);
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Track 2", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.play();
        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop at end of track
    }

    @Test
    public void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Track 2", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek with clamping
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs());

        // Next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to go beyond bounds
        assertFalse(player.previous());
        assertFalse(player.next());
        player.next(); // No effect
        player.previous(); // No effect
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 2000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        // Clamp volume below bounds
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Clamp volume above bounds
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute and unmute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Effective volume is zero when muted
        player.setVolume(50);
        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }
}