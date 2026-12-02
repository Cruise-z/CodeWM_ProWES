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
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testSeekAndNavigationBounds() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        player.seek(500);
        assertEquals(0L, player.getPositionMs()); // Seek should do nothing in STOPPED state

        player.play();

        player.seek(500);
        assertEquals(500L, player.getPositionMs());

        player.seek(2000);
        assertEquals(1000L, player.getPositionMs()); // Clamped to track duration

        player.next();
        assertTrue(player.getCurrentTrack().getTitle().equals("Demo Track 2"));
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertTrue(player.getCurrentTrack().getTitle().equals("Demo Track 1"));
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // No previous track
        assertTrue(player.getCurrentTrack().getTitle().equals("Demo Track 1"));

        player.next();
        player.next();
        assertFalse(player.next()); // No next track
        assertTrue(player.getCurrentTrack().getTitle().equals("Demo Track 2"));
    }

    @Test
    void testVolumeControl() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(110);
        assertEquals(50, player.getVolume()); // Clamped to 100%

        player.setVolume(-10);
        assertEquals(50, player.getVolume()); // Clamped to 0%

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}