import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize Playlist with sample tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 2500));
        playlist.add(new Main.MediaTrack("track2", "Track Two", 3000));

        // Initialize Player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStopTick() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Pause changes state but keeps position
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(500L, player.getPositionMs());

        // Stop resets state and position
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testSeek() {
        player.play();

        // Initial track is track1 with duration 2500ms
        assertEquals(2500L, player.getDurationMs());

        // Seek clamps to upper bound
        player.seek(3000L);
        assertEquals(2500L, player.getPositionMs());

        // Seek clamps to lower bound
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        // Valid seek within bounds updates position
        player.seek(1000L);
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    void testNextPreviousNavigation() {
        player.play();

        // Initial track is track1, index is 0
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getCurrentIndex());

        // Next moves to track2, index is 1
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());

        // Previous moves back to track1, index is 0
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getCurrentIndex());

        // Previous at track1 stops the player
        player.previous();
        assertNull(player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());

        // Reset position to end of current track
        player.play();
        player.seek(2500L);

        // Tick to end of current track
        player.tick(2500L);

        // Stop at end of current track
        player.next();
        assertNull(player.getCurrentTrack());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeMuteUnmuteEffectiveVolume() {
        // Initial volume is 100 and not muted
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Mute sets volume to 0 and flags as muted
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Change volume while muted keeps effective volume at 0
        player.setVolume(50);
        assertTrue(player.isMuted());
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Clamp volume between 0 and 100
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Muted volume clamps to 0 regardless
        player.setVolume(50);
        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    void testMainBootstrap() {
        // Bootstrap the player through Main.main
        Main.main(new String[0]);

        // No assertions needed as Main.main() is expected to run cleanly
        // without IO or environment interactions.
    }
}