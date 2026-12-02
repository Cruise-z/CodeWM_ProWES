import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Start playing
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Advance 500 ms
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Pause
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        // Advance 500 ms when paused, position should remain the same
        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PAUSED, player.getState());

        // Stop
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testSeekBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Seek to position beyond track duration should clamp to max
        player.play();
        player.seek(2500);
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek to negative position should clamp to min
        player.seek(-100);
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek within bounds should be accepted
        player.seek(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        // Seek after stopping, should remain stopped
        player.stop();
        player.seek(1500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 3000));

        Main.Player player = new Main.Player(playlist);

        // Move to the next track
        player.play();
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(1, player.getCurrentIndex());

        // Move to the next track again should result in stop as no next track
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back previous track
        player.play();
        assertTrue(player.next());
        assertTrue(player.previous());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());

        // Move previous track again should result in stop as no prev track
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek to the end and play, then next should result in stop as no next track
        player.play();
        player.seek(2000);
        player.tick(0);
        assertFalse(player.next());
        assertEquals(Main.State.STOPPED, player.getState());

        // Seek to the end and play, then seek previous should result in stop as no prev track
        player.play();
        player.seek(2000);
        player.tick(0);
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back previous track when stopped, should remain stopped
        player.stop();
        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());

        // Move back previous track when stopped, then next should be accepted and play the current track
        player.play();
        assertTrue(player.next());
        assertFalse(player.previous());
        assertTrue(player.next());
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 2000));

        Main.Player player = new Main.Player(playlist);

        // Check initial settings
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());

        // Increase volume above max
        player.setVolume(150);
        assertEquals(100, player.getVolume());

        // Decrease volume below min
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());

        // Muted player should have effective volume 0
        assertEquals(0, player.getEffectiveVolume());

        // Increase volume and check effective volume is still zero
        player.setVolume(75);
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());

        // Check effective volume matches volume after unmuting
        assertEquals(75, player.getEffectiveVolume());

        // Mute again to check effective volume is zero
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }
}