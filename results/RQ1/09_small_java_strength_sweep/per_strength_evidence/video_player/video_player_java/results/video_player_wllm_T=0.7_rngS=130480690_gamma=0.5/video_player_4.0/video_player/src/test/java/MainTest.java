import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {
    @Test
    void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500 ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Advance 500 ms when paused, state remains PAUSED, position does not change
        player.tick(500);
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    void testSeekBoundsClamp() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        player.play();

        // Seek to 1500 ms within the valid range
        assertEquals(1500L, player.seek(1500L));
        assertEquals(1500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to 2500 ms, clamp to 2000 ms due to track duration bounds
        assertEquals(2000L, player.seek(2500L));
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek to negative time, clamp to 0 ms due to lower bound
        player.play();
        assertEquals(0L, player.seek(-100L));
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to 0 ms, clamp to 0 ms due to lower bound
        assertEquals(0L, player.seek(0L));
    }

    @Test
    void testNavigationNextPreviousBoundsResetStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        player.play();

        // Move to the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Move to the next track again (exceeds playlist bounds)
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Move back to the previous track again (exceeds playlist bounds)
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move forward and reach the end
        player.play();
        player.next();
        player.next(); // This should cause the player to stop as next() returns false and stops the player

        // Ensure the player stops after reaching the end
        assertEquals(Main.State.STOPPED, player.getState());

        // Move forward and check the state does not change from STOPPED
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move backward and check the state does not change from STOPPED
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move forward and play the first track
        player.play();

        // Move forward and play the second track
        player.next();

        // Move backward and play the first track again
        player.previous();
        assertEquals(Main.State.PLAYING, player.getState());
    }

    @Test
    void testVolumeControlMuteUnmute() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        // Increase volume above max (clamps to 100)
        player.setVolume(200);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());

        // Muted state does not change volume but sets effective volume to 0
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(100, player.getVolume());

        // Increase volume above max (clamps to 100) while muted
        player.setVolume(200);
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(200, player.getVolume());

        // Increase volume below min (clamps to 0) while muted
        player.setVolume(-20);
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(0, player.getVolume());

        // Mute again (no change as already muted)
        player.mute();
        assertTrue(player.isMuted());

        // Unmute, volume is the previously set (0) because it was clamped while muted
        player.unmute();
        assertFalse(player.isMuted());

        // Increase volume within range while unmuted
        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        assertEquals(75, player.getVolume());

        // Mute again (clamps to 0)
        player.mute();
        assertTrue(player.isMuted());

        // Unmute, volume is the previously set (75)
        player.unmute();
        assertFalse(player.isMuted());

        // Increase volume within range while unmuted
        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());
        assertEquals(50, player.getVolume());

        // Mute again (clamps to 0)
        player.mute();

        // Increase volume below min while muted
        player.setVolume(-20);
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(-20, player.getVolume());

        // Mute again (no change as already muted)
        player.mute();

        // Unmute, volume is the previously set (-20) clamps to 0 because it was clamped while muted
        player.unmute();

        // Increase volume within range while unmuted
        player.setVolume(50);
        assertEquals(50, player.getEffectiveVolume());
        assertEquals(50, player.getVolume());
    }
}