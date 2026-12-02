import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("track1", "Song One", 30000); // 30 seconds
        track2 = new Main.MediaTrack("track2", "Song Two", 45000); // 45 seconds
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(10000); // Play for 10 seconds
        assertEquals(10000, player.getPositionMs());
        player.tick(25000); // Play for another 25 seconds
        assertEquals(30000, player.getPositionMs()); // Should be clamped at duration of track1
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex()); // Should move to next track and stop
    }

    @Test
    public void testSeekNavigation() {
        player.seek(25000); // Seek to 25 seconds
        assertEquals(25000, player.getPositionMs());
        player.seek(-1000); // Seek below 0
        assertEquals(0, player.getPositionMs());
        player.seek(50000); // Seek above duration
        assertEquals(30000, player.getPositionMs()); // Clamped at duration of track1

        assertTrue(player.next()); // Move to next track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.next()); // No next track

        assertTrue(player.previous()); // Move to previous track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.previous()); // No previous track
    }

    @Test
    public void testVolumeMute() {
        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120); // Volume above max
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Volume below min
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
    }
}