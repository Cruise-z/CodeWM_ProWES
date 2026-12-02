import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize Playlist with sample MediaTracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("2", "Demo Track 2", 3000));

        // Initialize Player with Playlist
        player = new Main.Player(playlist);

        // Initialize Deterministic Clock
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayerStateTransitions() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick the player while PAUSED, position should remain unchanged
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndEndOfTrackStop() {
        // Start playing
        player.play();

        // Seek to a valid position
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        // Seek beyond track duration, should clamp to end
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());

        // Tick beyond track duration, should auto STOP
        player.play();
        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testNextPreviousNavigation() {
        // Start playing first track
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Go to next track
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Go back to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Try to go previous when already on first track
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeAndMute() {
        // Initial volume
        assertEquals(50, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Change volume while muted, effective volume should remain 0
        player.setVolume(25);
        assertEquals(25, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute, effective volume should match set volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(25, player.getEffectiveVolume());

        // Clamp volume set below min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Clamp volume set above max
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Reset to default volume
        player.setVolume(50);
        assertEquals(50, player.getVolume());

    }
}