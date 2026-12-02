
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo 1", 1500));
        playlist.add(new Main.MediaTrack("t2", "Demo 2", 2000));

        // Create a player with the playlist
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlaybackStateMachine() {
        // Verify initial state
        assertEquals(Main.State.STOPPED, player.getState());

        // Play and check state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player forward
        player.tick(500);
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(500, player.getPositionMs());

        // Tick the player to the end of the track
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        // Cannot play when playlist is empty
        player.stop();
        playlist = new Playlist();
        player = new Main.Player(playlist);
        player.play();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        // Play the first track
        player.play();

        // Seek within the first track
        long seekPosition = player.seek(700);
        assertEquals(700, seekPosition);

        // Seek beyond the duration of the first track, clamps to duration
        long seekEndPosition = player.seek(2000);
        assertEquals(1500, seekEndPosition);

        // Seek before the start of the first track, clamps to 0
        long seekStartPosition = player.seek(-100);
        assertEquals(0, seekStartPosition);

        // Move to the next track
        boolean nextTrackResult = player.next();
        assertTrue(nextTrackResult);
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after moving to next track
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo 2", player.getCurrentTrack().getTitle());

        // Move to the previous track
        boolean previousTrackResult = player.previous();
        assertTrue(previousTrackResult);
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop after moving to previous track
        assertEquals(0, player.getPositionMs());
        assertEquals("Demo 1", player.getCurrentTrack().getTitle());

        // Cannot move next when playlist is empty
        player.stop();
        playlist = new Playlist();
        player = new Main.Player(playlist);
        assertFalse(player.next());

        // Cannot move previous when playlist is empty
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        // Verify initial volume settings
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume within bounds and verify
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());

        // Set volume above bounds and verify clamping
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below bounds and verify clamping
        player.setVolume(-15);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Mute player and verify effective volume
        player.setVolume(60);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player and verify effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        // Invoke the main method entry point
        Main.main(new String[0]);
        // Note: This test ensures that the main method runs without exceptions. Since the main
        // method contains only demonstration calls, this should suffice for headless testing.
    }
}