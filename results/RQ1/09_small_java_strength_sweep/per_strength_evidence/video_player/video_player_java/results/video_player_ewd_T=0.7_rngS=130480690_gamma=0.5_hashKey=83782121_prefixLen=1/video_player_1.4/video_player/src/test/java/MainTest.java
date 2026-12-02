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
        assertEquals(-1, player.getCurrentIndex());
    }

    @Test
    public void testTickProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.tick(10000); // Play for 10 seconds
        assertEquals(10000, player.getPositionMs());
        player.tick(30000); // Play for another 30 seconds
        assertEquals(30000, player.getPositionMs()); // Reached the end of track1
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(30000, player.getDurationMs());
    }

    @Test
    public void testSeekClamp() {
        player.play();
        player.seek(-1000); // Seeking before the track starts
        assertEquals(0, player.getPositionMs());
        player.seek(35000); // Seeking after the track ends
        assertEquals(30000, player.getPositionMs());
        player.seek(15000); // Valid seek within track
        assertEquals(15000, player.getPositionMs());
    }

    @Test
    public void testNextPrevious() {
        player.next(); // First track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        player.next(); // Second track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        assertFalse(player.next()); // No more tracks
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.previous(); // Back to first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        assertFalse(player.previous()); // No previous track
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(110); // Volume too high
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Volume too low
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75); // Valid volume
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}