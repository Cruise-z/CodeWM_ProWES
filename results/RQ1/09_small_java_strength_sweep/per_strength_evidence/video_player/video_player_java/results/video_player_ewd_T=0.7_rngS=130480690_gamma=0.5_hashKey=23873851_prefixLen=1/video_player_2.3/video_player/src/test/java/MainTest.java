import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that the main method runs without errors.
        // Since the main method is minimal and deterministic, it should return cleanly.
        Main.main(new String[]{});
    }

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo1", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo2", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause the track
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick the player (no change expected)
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Resume playing the track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player until end of track
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo1", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo2", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        // Seek within bounds
        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        // Seek out of upper bounds
        player.seek(5000L);
        assertEquals(2000L, player.getPositionMs());

        // Seek out of lower bounds
        player.seek(-500L);
        assertEquals(0L, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Demo2", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());

        // Move to previous track
        assertTrue(player.previous());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Demo1", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());

        // Try moving out of bounds to previous track
        assertFalse(player.previous());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Demo1", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());

        // Try moving out of bounds to next track
        player.next();
        player.next();
        assertFalse(player.next());
        assertNotNull(player.getCurrentTrack());
        assertEquals("Demo2", player.getCurrentTrack().getTitle());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo1", 2000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        // Initial volume and mute state
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume out of upper bounds
        player.setVolume(200);
        assertEquals(100, player.getVolume());

        // Set volume out of lower bounds
        player.setVolume(-50);
        assertEquals(0, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        // Mute the player again and set volume
        player.mute();
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }
}