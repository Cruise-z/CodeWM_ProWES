import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize a new playlist
        playlist = new Main.Playlist();
        // Add some tracks to the playlist
        playlist.add(new Main.MediaTrack("track1", "First Track", 2000));
        playlist.add(new Main.MediaTrack("track2", "Second Track", 3000));
        // Initialize a player with the playlist
        player = new Main.Player(playlist);
        // Initialize a deterministic clock
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayPauseStopTick() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance time by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        // Position should remain unchanged
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        // Position resets to 0
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeek() {
        // Start playing the first track
        player.play();

        // Seek to 1000ms
        player.seek(1000);
        assertEquals(1000, player.getPositionMs());

        // Attempt to seek before the track starts
        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        // Attempt to seek beyond the track's duration
        player.seek(5000);
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        // Start playing the first track
        player.play();

        // Go to the next track
        boolean hasNext = player.next();
        assertTrue(hasNext);
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to go to the next track again (should fail)
        hasNext = player.next();
        assertFalse(hasNext);
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Go back to the previous track
        boolean hasPrev = player.previous();
        assertTrue(hasPrev);
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Attempt to go back further than the playlist allows (should fail)
        hasPrev = player.previous();
        assertFalse(hasPrev);
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeAndMute() {
        // Initial volume and mute state
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Adjust volume while muted (no change to effective volume)
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute and verify that effective volume reflects the current volume level
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Attempt to set volume out of valid range
        player.setVolume(200);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Reset to default volume
        player.setVolume(50);
        player.setVolume(100);
        assertEquals(100, player.getVolume());
    }

    @Test
    public void testMainEntryCleanReturn() {
        // Invoke the main method
        Main.main(new String[]{});
        // No assertions needed as main should execute without errors and return cleanly
    }

    @Test
    public void testEmptyPlaylist() {
        // Initialize an empty playlist
        Main.Playlist emptyPlaylist = new Main.Playlist();
        // Initialize a player with the empty playlist
        Main.Player emptyPlaylistPlayer = new Main.Player(emptyPlaylist);

        // Attempt to play from an empty playlist
        emptyPlaylistPlayer.play();
        assertEquals(Main.State.STOPPED, emptyPlaylistPlayer.getState());

        // Attempt to get current track from an empty playlist
        Main.MediaTrack currentTrack = emptyPlaylistPlayer.getCurrentTrack();
        assertNull(currentTrack);

        // Attempt to tick with an empty playlist
        emptyPlaylistPlayer.tick(500);
        assertEquals(0, emptyPlaylistPlayer.getPositionMs());
    }
}