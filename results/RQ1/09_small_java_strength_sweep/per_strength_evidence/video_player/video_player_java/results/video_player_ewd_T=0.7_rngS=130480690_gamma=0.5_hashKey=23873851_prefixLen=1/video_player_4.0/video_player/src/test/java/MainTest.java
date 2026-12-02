import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize playlist
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 2500));
        playlist.add(new Main.MediaTrack("track2", "Track Two", 3000));

        // Initialize player with playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayerStateTransitions() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts at track 0 and switches state to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertNotNull(player.getCurrentTrack());

        // Tick advances positionMs and keeps playing
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pausing changes state from PLAYING to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Resuming after pause sets state back to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Stopping sets state back to STOPPED and resets track
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    void testSeekClampAndEndStopBehavior() {
        // Start playing the first track
        player.play();

        // Seek should be bounded between [0, duration]
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        // Exceeding duration clamps to end of track
        player.seek(5000);
        assertEquals(2500, player.getPositionMs());

        // Negative values clamp to zero
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Tick beyond duration stops the player
        player.play();
        player.tick(2500);
        assertEquals(2500, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testNextPreviousNavigationBounds() {
        // Start playing the first track
        player.play();

        // Navigating to next track changes index and resets positionMs to zero
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        // Navigating to previous track changes index back and resets positionMs to zero
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        // Attempt to move to previous track when already on first track fails
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
    }

    @Test
    void testVolumeClampMuteUnMute() {
        // Initial volume should be set correctly
        assertEquals(50, player.getVolume());

        // Muting should set effective volume to zero
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Un-muting should restore effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Setting valid volume should update effectively and remain unchanged
        player.setVolume(40);
        assertEquals(40, player.getVolume());

        // Invalid volumes should throw an exception
        Exception e = assertThrows(IllegalArgumentException.class, () -> player.setVolume(-10));
        assertEquals("Volume must be in [0-100]: -10", e.getMessage());

        Exception e2 = assertThrows(IllegalArgumentException.class, () -> player.setVolume(255));
        assertEquals("Volume must be in [0-100]: 255", e2.getMessage());

        // Muted volume should remain zero despite setVolume calls
        player.setVolume(50);
        player.mute();
        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(25, player.getEffectiveVolume());

    }

    private void assertNotNull(Main.MediaTrack currentTrack) {
        // Custom assertNotNull method as JUnit's assertNull is typically used
        // Here we simply check if the object is not null and throws an error message if null.
        if (currentTrack == null) {
            throw new AssertionError("Expected non-null but found null");
        }
    }

}