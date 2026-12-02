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
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play from STOPPED to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance position when playing
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());

        // Pause from PLAYING to PAUSED
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Tick should not advance position when paused
        player.tick(1000);
        assertEquals(2000, player.getPositionMs());

        // Play from PAUSED to PLAYING
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should advance position when playing
        player.tick(2000);
        assertEquals(4000, player.getPositionMs());

        // Reached the end of the track, go to next track
        player.tick(1000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 4000));
        Main.Player player = new Main.Player(playlist);

        // Seek within the first track
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek outside the valid range of the first track, clamps to 3000
        player.seek(6000);
        assertEquals(3000, player.getPositionMs());

        // Navigate to the next track, resets position and stops
        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Navigate to the previous track, resets position and stops
        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Cannot navigate beyond the start of the playlist
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 3000));
        Main.Player player = new Main.Player(playlist);

        // Default volume is 50
        assertEquals(50, player.getVolume());

        // Set volume to 75
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        // Seek outside the valid range, clamps to 100
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Seek outside the valid range, clamps to 0
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute player, effective volume is 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute player, effective volume is equal to volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        
        // Increase volume to 90 and check effective volume
        player.setVolume(90);
        assertEquals(90, player.getEffectiveVolume());
    }
}