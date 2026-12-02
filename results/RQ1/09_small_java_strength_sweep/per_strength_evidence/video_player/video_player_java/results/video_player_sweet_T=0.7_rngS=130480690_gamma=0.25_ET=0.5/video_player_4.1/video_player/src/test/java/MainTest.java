import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMain() {
        // This test ensures that Main.main runs without exceptions and completes successfully.
        Main.main(new String[]{});
    }

    @Test
    void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play transitions to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position when playing
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Pause transitions to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick does not advance position when paused
        player.tick(1000);
        assertEquals(2000, player.getPositionMs());

        // Play transitions back to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick advances position when playing
        player.tick(2000);
        assertEquals(4000, player.getPositionMs());

        // Reached the end of the track, stops the player
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        // Seek within the first track
        player.seek(2500);
        assertEquals(2500, player.getPositionMs());

        // Seek outside the valid range should clamp to bounds
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());
        player.seek(4000);
        assertEquals(3000, player.getPositionMs()); // Duration of first track is 3000

        // Navigate to the next track, which resets position and sets STOPPED
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2, player.getCurrentIndex());

        // Navigate back to the previous track, which resets position and sets STOPPED
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Cannot navigate beyond the start of the playlist
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Cannot navigate beyond the end of the playlist
        assertFalse(player.next());
        assertFalse(player.next());
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(2, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Volume is initially 50 and not muted
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max should clamp to 100
        player.setVolume(120);
        assertEquals(100, player.getVolume());

        // Decrease volume below min should clamp to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute reduces effective volume to 0 while maintaining actual volume value
        player.setVolume(75);
        player.mute();
        assertEquals(75, player.getVolume());
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores effective volume to actual volume value
        player.unmute();
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}