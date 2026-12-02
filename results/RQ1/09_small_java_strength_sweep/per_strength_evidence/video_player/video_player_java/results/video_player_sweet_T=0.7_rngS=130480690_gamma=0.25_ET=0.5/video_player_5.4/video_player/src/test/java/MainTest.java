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

        // Play from STOPPED to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance positionMs without exceeding duration
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        assertFalse(player.getState() == Main.State.STOPPED);

        // Advance another 2500 ms, which is past track 1's duration (4000 ms)
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());

        // Position should have clamped to 4000 ms due to track duration
        assertEquals(4000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 6000));
        Main.Player player = new Main.Player(playlist);

        // Seek within the boundaries of the current track
        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        // Seek outside the boundaries should clamp to track duration
        player.seek(5000);
        assertEquals(4000, player.getPositionMs());

        // Navigate to next track, which resets positionMs to 0 and sets state to STOPPED
        assertTrue(player.next());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to previous track, which resets positionMs to 0 and sets state to STOPPED
        assertTrue(player.previous());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot navigate backward past the first track
        assertFalse(player.previous());

        // Navigate back to last track, which resets positionMs to 0 and sets state to STOPPED
        assertTrue(player.next());
        assertFalse(player.next());

        // Cannot navigate forward past the last track
        assertFalse(player.next());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 4000));
        Main.Player player = new Main.Player(playlist);

        // Check default volume is 50 and effective volume is equal to volume because un-muted
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());

        // Increase volume above max (100) should clamp to 100
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Decrease volume below min (0) should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // When muting, effective volume becomes 0 while volume is kept preserved
        player.setVolume(75);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(75, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // When unmuting, effective volume becomes same as volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}