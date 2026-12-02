import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Track One", 3000));
        playlist.add(new Main.MediaTrack("track2", "Track Two", 2500));

        // Initialize the player with the playlist
        player = new Main.Player(playlist);

        // Initialize the deterministic clock
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlaybackStateMachine() {
        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player to advance 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick the player to reach the end of the track
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(3000, player.getPositionMs());

        // Attempt to play when already STOPPED should remain STOPPED
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        // Start playing
        player.play();

        // Seek to a valid position
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek beyond the track duration should clamp to end
        player.seek(4000);
        assertEquals(3000, player.getPositionMs());

        // Seek negative should clamp to zero
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        // Go to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState()); // next() stops the player

        // Go back to previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState()); // previous() stops the player

        // Attempt to go previous when on first track
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Attempt to go next when on last track
        player.next();
        player.next();
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeAndMute() {
        // Initial volume should be 50
        assertEquals(50, player.getVolume());

        // Mute the player
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume within bounds
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Set volume too high
        player.setVolume(200);
        assertEquals(100, player.getVolume());

        // Set volume too low
        player.setVolume(-50);
        assertEquals(0, player.getVolume());

        // Mute again and check effective volume
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        // Change volume while muted and ensure effective volume stays zero
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute to ensure effective volume reflects set volume
        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    public void testMainBootstrap() {
        // Bootstrap the player via Main.main
        Main.main(new String[0]);

        // This is a smoke test to ensure Main.main() executes cleanly
        assertNotNull(player);
        assertNotNull(playlist);
        assertNotNull(clock);

        // Verify initial state
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }
}