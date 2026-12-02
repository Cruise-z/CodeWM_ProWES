import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("track1", "Track One", 5000);
        MediaTrack track2 = new MediaTrack("track2", "Track Two", 7000);
        playlist.add(track1);
        playlist.add(track2);
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(State.STOPPED, player.getState());
        player.play();
        assertEquals(State.PLAYING, player.getState());
        player.pause();
        assertEquals(State.PAUSED, player.getState());
        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        player.tick(2000);
        assertEquals(3000, player.getPositionMs());
        player.tick(5000); // Should reach the end of the first track
        assertEquals(State.STOPPED, player.getState());
        assertEquals(5000, player.getPositionMs());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        assertEquals(0, player.getPositionMs());
        player.seek(-1000); // Should clamp to 0
        assertEquals(0, player.getPositionMs());
        player.seek(6000); // Should clamp to duration of the track
        assertEquals(5000, player.getPositionMs());
        player.seek(3000); // Valid seek within bounds
        assertEquals(3000, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // Should fail, already at the first track
        assertTrue(player.next()); // Should succeed, move to second track
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next()); // Should fail, already at the last track
        assertTrue(player.previous()); // Should succeed, return to first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeMuteControl() {
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Should clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Should clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.mute();
        assertEquals(50, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
    }
}