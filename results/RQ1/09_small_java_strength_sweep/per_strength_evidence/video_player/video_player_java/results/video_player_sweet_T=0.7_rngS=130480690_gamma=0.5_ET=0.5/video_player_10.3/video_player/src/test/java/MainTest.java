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
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Start in STOPPED state
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts playback
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick moves the position forward
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        // Clamps position at the end of the track
        player.tick(600);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        // Stopped after reaching EOF
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Cannot seek while stopped
        assertEquals(0L, player.seek(500));

        // Cannot move to the next track when stopped
        assertFalse(player.next());

        // Cannot move to the previous track when stopped
        assertFalse(player.previous());
    }

    @Test
    void testSeekAndNavigationWithBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        playlist.add(new Main.MediaTrack("t2", "Another Demo", 2000));
        Main.Player player = new Main.Player(playlist);

        // Seek within the current track
        player.play();
        player.play();
        assertEquals(0L, player.seek(500));
        assertEquals(500L, player.getPositionMs());

        // Seek past the end of the current track clamps to the end
        assertEquals(1000L, player.seek(2000));
        assertEquals(1000L, player.getPositionMs());

        // Seek to negative time clamps to 0
        assertEquals(0L, player.seek(-100));
        assertEquals(0L, player.getPositionMs());

        // Move to the next track
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals((Long) 2000L, player.getDurationMs());

        // Move back to the previous track
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals((Long) 1000L, player.getDurationMs());

        // Cannot move previous if already the first track
        assertFalse(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());

        // Cannot move next if already the last track
        assertTrue(player.next());
        assertTrue(player.next());
        assertFalse(player.next());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo", 1000));
        Main.Player player = new Main.Player(playlist);

        // Check volume and mute defaults
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());

        // Mute reduces effective volume to 0
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume and check effective volume remains 0 while muted
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute restores effective volume corresponding to actual volume value
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        // Increase volume above max
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Decrease volume below min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
    }
}