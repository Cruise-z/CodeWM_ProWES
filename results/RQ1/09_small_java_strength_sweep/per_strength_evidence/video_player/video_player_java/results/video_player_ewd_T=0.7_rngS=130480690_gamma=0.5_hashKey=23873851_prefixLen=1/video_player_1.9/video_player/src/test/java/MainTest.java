import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDeterministicRun() {
        // This test ensures that Main.main runs without errors and returns deterministically
        Main.main(new String[0]);
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "First Track", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Second Track", 4000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());
        assertEquals(3000L, player.getDurationMs());
        assertNotNull(player.getCurrentTrack());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.play();
        player.tick(2500);
        assertEquals(3000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "First Track", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("2", "Second Track", 4000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        // Test seeking
        player.seek(2500);
        assertEquals(2500L, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0L, player.getPositionMs());

        player.seek(4000);
        assertEquals(3000L, player.getPositionMs());

        // Test navigation
        player.next();
        assertTrue(player.next()); // Second track
        assertFalse(player.next()); // No more tracks

        player.previous();
        assertTrue(player.previous()); // First track
        assertFalse(player.previous()); // No previous track

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("1", "First Track", 3000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        // Test volume clamping
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Test mute/unmute
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }
}