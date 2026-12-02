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
        assertEquals(Main.State.STOPPED, player.getState()); // Should automatically stop at the end of the track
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

        // Test seeking within bounds
        player.seek(1000L);
        assertEquals(1000L, player.getPositionMs());

        // Test seeking below lower bound
        player.seek(-500L);
        assertEquals(0L, player.getPositionMs());

        // Test seeking above upper bound
        player.seek(5000L);
        assertEquals(2000L, player.getPositionMs());

        // Test navigating to next track
        assertTrue(player.next());
        assertEquals(0L, player.getPositionMs());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Track 2", player.getCurrentTrack().getTitle());
        assertEquals(Main.State.STOPPED, player.getState());

        // Test navigating to previous track
        assertTrue(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Track 1", player.getCurrentTrack().getTitle());
        assertEquals(Main.State.STOPPED, player.getState());

        // Test navigating beyond the first track
        assertFalse(player.previous());
        assertEquals(0L, player.getPositionMs());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Track 1", player.getCurrentTrack().getTitle());
        assertEquals(Main.State.STOPPED, player.getState());

        // Test navigating beyond the last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Track 2", player.getCurrentTrack().getTitle());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "Track 1", 2000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        // Initial volume should be 50 (default)
        assertEquals(50, player.getVolume());

        // Test setting volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Test setting volume below lower bound
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Test setting volume above upper bound
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Test mute/unmute functionality
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}