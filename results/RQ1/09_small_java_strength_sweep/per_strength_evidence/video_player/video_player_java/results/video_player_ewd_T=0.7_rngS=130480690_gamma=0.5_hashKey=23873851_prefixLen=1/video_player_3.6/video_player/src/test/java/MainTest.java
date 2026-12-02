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

        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        player.seek(-100L); // Clamp to minimum position 0L
        assertEquals(0L, player.getPositionMs());

        player.seek(2500L); // Clamp to maximum position 2000L, duration of current track
        assertEquals(2000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Stop at end of track

        player.next();
        player.play();
        player.tick(4000L); // Tick past the track duration to ensure it stops
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testNextPreviousNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Track One", 2000);
        Main.MediaTrack track2 = new Main.MediaTrack("track2", "Track Two", 3000);
        Main.MediaTrack track3 = new Main.MediaTrack("track3", "Track Three", 2500);
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        Main.Player player = new Main.Player(playlist);
        player.play();

        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(track2.getId(), player.getCurrentTrack().getId());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1.getId(), player.getCurrentTrack().getId());
        assertEquals(0L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        player.next();
        player.next(); // Attempt to go beyond the last track
        assertNotNull(player.getCurrentTrack());
        assertEquals(track3.getId(), player.getCurrentTrack().getId());

        player.previous();
        player.previous();
        player.previous(); // Attempt to go before the first track
        assertNotNull(player.getCurrentTrack());
        assertEquals(track1.getId(), player.getCurrentTrack().getId());
    }

    @Test
    void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track1", "Track One", 2000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(101);
        assertEquals(100, player.getVolume()); // Clamp to maximum 100

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Clamp to minimum 0

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume()); // Assuming volume was set to 50 previously
    }

    @Test
    void testMainEntry() {
        // This is a basic test to ensure that Main.main() can run successfully without errors.
        Main.main(new String[]{});
    }
}