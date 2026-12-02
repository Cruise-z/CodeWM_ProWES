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

        // Play starts the first track and changes state to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances the position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause changes state to PAUSED but keeps the position
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());

        // Tick does not advance the position when paused
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Stop sets the position back to 0 and changes state to STOPPED
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 2000));
        Main.Player player = new Main.Player(playlist);

        // Seek clamps to [0, duration]
        player.play();
        assertEquals(0L, player.seek(-100)); // Seek to negative position
        assertEquals(0L, player.getPositionMs());
        assertEquals(1000L, player.seek(2000)); // Seek past track duration
        assertEquals(1000L, player.getPositionMs());
        assertEquals(500L, player.seek(500)); // Seek within track duration
        assertEquals(500L, player.getPositionMs());

        // Next track resets position and sets state to STOPPED
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Previous track resets position and sets state to STOPPED
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Trying to previous at the first track does nothing
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Trying to next at the last track does nothing
        player.seek(1000); // Seek to the end of the track
        player.play(); // Ensure we're playing the last track
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume clamps to [0, 100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute sets effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores original volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}