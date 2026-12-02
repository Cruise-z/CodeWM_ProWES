
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerPlayPauseStop() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();

        player.tick(1000);
        assertEquals(1000L, player.getPositionMs());

        player.tick(4000);
        assertEquals(5000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerSeekAndBoundaryConditions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();

        assertEquals(0L, player.seek(-1000)); // Seek to -1000 should clamp to 0
        assertEquals(0L, player.getPositionMs());

        assertEquals(4000L, player.seek(4000)); // Seek to 4000 should work
        assertEquals(4000L, player.getPositionMs());

        assertEquals(5000L, player.seek(6000)); // Seek to 6000 should clamp to 5000 and stop
        assertEquals(5000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerNextPrevious() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 6000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        assertEquals(-1, player.getCurrentIndex()); // No track loaded initially

        player.next();
        assertEquals(0, player.getCurrentIndex()); // First track loaded
        assertEquals(0L, player.getPositionMs());

        player.tick(2000);
        assertEquals(2000L, player.getPositionMs());

        player.next();
        assertEquals(0L, player.getPositionMs()); // Move to second track and reset position
        assertEquals(1, player.getCurrentIndex());

        player.tick(7000);
        assertEquals(6000L, player.getPositionMs()); // At end of track 2

        player.next();
        assertEquals(-1, player.getCurrentIndex()); // Next from last track stops playback
        assertEquals(0L, player.getPositionMs());

        player.previous();
        assertEquals(0L, player.getPositionMs()); // Move to previous (track 2) and reset position
        assertEquals(1, player.getCurrentIndex());

        player.previous();
        assertEquals(0L, player.getPositionMs()); // Move to previous (track 1) and reset position
        assertEquals(0, player.getCurrentIndex());

        player.previous();
        assertEquals(-1, player.getCurrentIndex()); // Previous from first track stops playback
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPlayerVolumeMute() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 5000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume()); // Default volume is 50
        assertEquals(50, player.getEffectiveVolume()); // Effective volume is also 50 when not muted

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume()); // Volume should be clamped at 100
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(0);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume()); // Volume should be clamped at 0
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Effective volume is 0 when muted

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume()); // Effective volume is back to actual volume
    }
}