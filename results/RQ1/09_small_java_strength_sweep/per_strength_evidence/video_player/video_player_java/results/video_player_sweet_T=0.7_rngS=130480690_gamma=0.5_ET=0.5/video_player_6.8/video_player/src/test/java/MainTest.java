import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMain() {
        // This test ensures that Main.main runs without exceptions, which is the primary contract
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

        // Advance 500 ms
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Advance another 1500 ms, reaching song end
        player.tick(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("t2", "Demo Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Seek to 2500 ms, which is past the end of the current track
        player.seek(2500);
        assertEquals(2000, player.getPositionMs()); // Clamped to track duration

        // Seek to 0 ms, which is the start of the current track
        player.seek(0);
        assertEquals(0, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back to the first track
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(Main.State.STOPPED, player.getState());

        // Ensure we stay at the current track when moving backward at the start
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());

        // Ensure we stay at the current track when moving forward at the end
        player.next();
        player.next(); // Move beyond bounds - last track
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Check the initial state
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume above max
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume below min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Restore to 60 volume and check effective volume is correct
        player.setVolume(60);
        assertEquals(60, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute to check effective volume reflects actual volume
        player.unmute();
        assertEquals(60, player.getEffectiveVolume());
    }
}