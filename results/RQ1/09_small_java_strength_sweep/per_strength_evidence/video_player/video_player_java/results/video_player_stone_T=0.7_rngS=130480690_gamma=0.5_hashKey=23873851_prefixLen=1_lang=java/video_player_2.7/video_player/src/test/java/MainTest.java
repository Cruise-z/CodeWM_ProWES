import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMain() {
        // This test ensures that the main method runs without errors.
        // Since the main method doesn't return anything or change global state,
        // we're verifying that it executes successfully.
        Main.main(new String[0]);
    }

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play should transition to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should progress time while in PLAYING
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause should transition to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(500, player.getPositionMs()); // Position doesn't change

        // Stop should transition to STOPPED and reset position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Demo Track 2", 3000));
        Main.Player player = new Main.Player(playlist);

        // Initial track is track1
        assertNotNull(player.getCurrentTrack());
        assertEquals("track1", player.getCurrentTrack().getId());

        // Seek within bounds
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek out of upper bounds
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());

        // Seek out of lower bounds
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Move to next track
        assertTrue(player.next());
        assertNotNull(player.getCurrentTrack());
        assertEquals("track2", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());

        // Move to previous track
        assertTrue(player.previous());
        assertNotNull(player.getCurrentTrack());
        assertEquals("track1", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());

        // Attempt to go previous when already on first track
        assertFalse(player.previous());
        assertNotNull(player.getCurrentTrack());
        assertEquals("track1", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());

        // Attempt to go next when already on last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertNotNull(player.getCurrentTrack());
        assertEquals("track2", player.getCurrentTrack().getId());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        Main.Player player = new Main.Player(playlist);

        // Initial volume is 50
        assertEquals(50, player.getVolume());

        // Set valid volume
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Clamp volume to upper bounds
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Clamp volume to lower bounds
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute sets effective volume to 0
        player.unmute();
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}