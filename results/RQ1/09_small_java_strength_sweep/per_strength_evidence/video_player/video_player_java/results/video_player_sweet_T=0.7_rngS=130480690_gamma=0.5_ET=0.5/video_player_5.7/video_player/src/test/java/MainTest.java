import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMain() {
        // This test ensures that Main.main runs without exceptions and returns cleanly
        Main.main(new String[] {});
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick the player by 500ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Reach the end of the track
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Seek to 1500ms within bounds
        player.seek(1500);
        assertEquals(1500, player.getPositionMs());

        // Seek to 2500ms, which is out of bounds and should clamp to 2000ms, stopping the player
        player.seek(2500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getPositionMs());

        // Seek to negative time, which should clamp to 0ms
        player.play();
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Navigate to the next track, which should be out of bounds and stop the player
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate to the previous track, which should be out of bounds and stop the player
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Check default volume settings
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        // Mute the player and check effective volume
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute the player and check effective volume
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Set volume below minimum and check clamping
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Set volume above maximum and check clamping
        player.setVolume(110);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
    }
}