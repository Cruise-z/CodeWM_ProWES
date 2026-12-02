import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600); // This should stop the player because 500 + 600 > 1000
        assertEquals(1000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(1000, player.getDurationMs());

        long newPosition = player.seek(1500); // Clamps to duration
        assertEquals(1000, newPosition);
        assertEquals(Main.State.STOPPED, player.getState());

        boolean nextTrackSuccess = player.next();
        assertTrue(nextTrackSuccess);
        assertEquals(2000, player.getDurationMs());
        assertEquals(0, player.getPositionMs()); // Position resets
        assertEquals(Main.State.STOPPED, player.getState());

        boolean previousTrackSuccess = player.previous();
        assertTrue(previousTrackSuccess);
        assertEquals(1000, player.getDurationMs());
        assertEquals(0, player.getPositionMs()); // Position resets
        assertEquals(Main.State.STOPPED, player.getState());

        boolean nextTrackEndSuccess = player.next();
        assertFalse(nextTrackEndSuccess); // No next track

        boolean previousTrackEndSuccess = player.previous();
        assertFalse(previousTrackEndSuccess); // Already at first track
    }

    @Test
    public void testVolumeAndMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamps to 0
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainDemoUsage() {
        Main.main(new String[]{});
        // Since the demo usage in Main does not affect global state and returns cleanly,
        // we just verify that no exceptions occur during execution.
    }
}