import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDeterministicDemo() {
        // This test ensures that Main.main runs without side effects and returns cleanly
        Main.main(new String[]{}); // No assertion needed as the method should simply execute without exceptions
    }

    @Test
    void testPlaybackStateMachine() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals.track1, player.getCurrentTrack());
        assertEquals(0, player.getCurrentIndex());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());
        assertEquals(Main.State.PLAYING, player.getState());

        player.play(); // Already playing, state remains PLAYING
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(null, player.getCurrentTrack());
        assertEquals(-1, player.getCurrentIndex()); // After stop, currentIndex goes to -1 as per design
    }

    @Test
    void testSeekAndNavigationWithBounds() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        player.play();

        // Seek within bounds
        assertEquals(500L, player.seek(500));
        assertEquals(500L, player.getPositionMs());

        // Seek to beginning
        assertEquals(0L, player.seek(-123)); // Out of lower bound, clamps to 0
        assertEquals(0L, player.getPositionMs());

        // Seek to end
        assertEquals(1000L, player.seek(2000)); // Out of upper bound, clamps to 1000
        assertEquals(1000L, player.getPositionMs());

        // Navigation
        assertFalse(player.next()); // Cannot go next as playlist has only one track
        assertEquals(Main.State.STOPPED, player.getState());

        assertTrue(player.previous()); // Navigate back after reaching playlist end
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go previous, already at first track
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeControlWithBounds() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        // Clamped Volume Set
        assertEquals(0, player.getVolume());
        player.setVolume(-1); // Below bound, clamps to 0
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(150); // Above bound, clamps to 100
        assertEquals(100, player.getVolume());

        // Mute
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        // Unmute
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}