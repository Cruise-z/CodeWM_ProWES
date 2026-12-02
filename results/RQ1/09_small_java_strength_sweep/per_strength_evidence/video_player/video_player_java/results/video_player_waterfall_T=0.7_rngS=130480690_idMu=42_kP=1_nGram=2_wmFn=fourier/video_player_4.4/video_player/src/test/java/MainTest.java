import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.resume();
        assertEquals(Main.State.PLAYING, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    void testTickDrivenProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(500);
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stops at end-of-track
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        player.play();
        player.seek(2000); // Clamped to track duration
        assertEquals(1000, player.getPositionMs());

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        assertFalse(player.previous()); // Bounds check

        player.stop();
        assertFalse(player.next()); // Bounds check when stopped
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(110); // Clamped to max volume
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Clamped to min volume
        assertEquals(0, player.getVolume());
    }
}