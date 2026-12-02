import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Track One", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Track Two", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.play();
        player.tick(500);
        assertEquals(1000L, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    void testSeekAndEndOfTrackStop() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Track One", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Track Two", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        player.seek(1000L);
        assertEquals(1000L, player.getPositionMs());
        player.tick(1000L);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testNextPreviousNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Track One", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Track Two", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(2, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(2, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertFalse(player.getCurrentTrack() == null);
        assertEquals(2, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Track One", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Track Two", 3000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.setVolume(70);
        assertEquals(70, player.getVolume());

        player.setVolume(110);
        assertEquals(100, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    @Test
    void testMainEntry() {
        Main.main(new String[]{});
        // This test checks the entry point of the application runs without errors.
    }
}