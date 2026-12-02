import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        // Initialize a sample playlist with two tracks
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));

        // Initialize Player with the sample playlist
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        // Verify initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play the player
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause the player
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop the player
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testTickDrivenProgression() {
        // Play the player
        player.play();

        // Advance 2 seconds
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Advance another 2.5 seconds
        player.tick(2500);
        assertEquals(4000, player.getPositionMs()); // Position should clamp to track duration

        // Verify player state is STOPPED after advancing past track duration
        assertEquals(Main.State.STOPPED, player.getState());

        // Verify current track unchanged
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
    }

    @Test
    void testSeekBoundsAndNavigation() {
        // Seek within the valid duration of the first track
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek outside the valid duration of the first track, clamps to 4000ms
        player.seek(5000);
        assertEquals(4000, player.getPositionMs());

        // Navigate to the next track
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to the previous track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back out of bounds does nothing
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Navigate past the last track does nothing
        assertFalse(player.next());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        // Verify default volume is 100 and not muted
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume to 70 and verify
        player.setVolume(70);
        assertEquals(70, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(70, player.getEffectiveVolume());

        // Mute player, effective volume becomes 0
        player.mute();
        assertFalse(player.getVolume() == 0); // Check logical mute instead of setting volume to 0
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume reverts to last volume setting
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(70, player.getEffectiveVolume());

        // Seek volume above bounds and below bounds
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}