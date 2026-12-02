import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // This test ensures that Main.main runs without exceptions and completes successfully.
        Main.main(new String[]{});
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // After play, state is PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // After 2 seconds of playing, position is 2000ms
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // After 2.5 more seconds of playing, we reach the end of the track, so state is STOPPED
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());

        // After stop, we should remain stopped
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());

        // Position remains correct
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));
        Main.Player player = new Main.Player(playlist);

        // Seek within the valid range and play the track
        player.seek(2000);
        player.play();

        // Verify new position and playing state
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek outside the valid range and play the track
        player.seek(6000);
        // Position should clamp to track duration (4000ms)
        assertEquals(4000, player.getPositionMs());
        // After attempting to play, we should stay paused or stopped at the clamp point
        assertFalse(player.getState() == Main.State.PLAYING);

        // Navigate to the next track, which resets the position
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        // Verify new current track title
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        // Navigate back to the previous track, which resets the position
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        // Verify new current track title
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        // Navigate back when already at the first track, which resets the position and sets the state to STOPPED
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        Main.Player player = new Main.Player(playlist);

        // Check the default volume is 50 and effective volume matches default volume initially
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max (default 100 clamps to 100)
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        // Decrement volume below min (default 0 clamps to 0)
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Restore to 50 and enable mute feature, which clamps the effective volume to 0
        player.setVolume(50);
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Restore to 50 and un-mute which recovers original non-zero effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}