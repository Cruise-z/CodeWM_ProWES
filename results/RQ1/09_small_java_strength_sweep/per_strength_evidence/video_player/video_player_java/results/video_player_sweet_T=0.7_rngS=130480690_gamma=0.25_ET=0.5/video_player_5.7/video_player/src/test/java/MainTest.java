import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // This test ensures that Main.main runs without exceptions and demonstrates basic functionality.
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

        // Play from STOPPED state advances to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick updates positionMs correctly while playing
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Advance position beyond track duration triggers automatic STOPPED state
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());

        // Position reset at the end of the track
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));
        Main.Player player = new Main.Player(playlist);

        // Seek within the valid range does not change position beyond specified range
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek outside the valid range results in a boundary clamp value
        player.seek(6000); // Outside valid range as per first track, clamps to 4000ms only
        assertEquals(4000, player.getPositionMs());

        // Seek outside the valid range results in a boundary clamp value (second track)
        player.next();
        player.seek(7000); // Outside valid range as per second track, clamps to 6000ms only
        assertEquals(6000, player.getPositionMs());

        // Navigate using next advances to track two (index = 1)
        assertFalse(player.next()); // Reached the last track, cannot proceed to track beyond index 1
        assertEquals(1, player.getCurrentIndex());

        // Navigate using previous reverts to track one (index = 0)
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Navigate using previous beyond index zero should result in STOPPED state (index = -1)
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        Main.Player player = new Main.Player(playlist);

        // Verify default volume is properly initialized and effectiveVolume is calculated correctly based on muted state
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Verify effectiveVolume becomes effectively muted if mute is toggled to true
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Verify effectiveVolume becomes active if unmute is toggled to false and original volume is intact
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Verify effectiveVolume is properly capped within the valid volume ranges after setting invalid volumes (outside the valid volume ranges)
        player.setVolume(-10); // below the valid volume lower range boundary
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(110); // higher than the valid volume upper range boundary
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}