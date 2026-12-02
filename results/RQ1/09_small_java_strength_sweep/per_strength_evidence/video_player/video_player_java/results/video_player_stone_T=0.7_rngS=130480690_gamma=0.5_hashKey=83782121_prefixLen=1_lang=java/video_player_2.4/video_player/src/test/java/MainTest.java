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
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
        player.tick(3000);
        assertEquals(4000, player.getPositionMs());
        player.tick(2000); // Should go to STOPPED after reaching end of track
        assertEquals(5000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex()); // Automatically moves to next track
    }

    @Test
    public void testSeekAndNavigationBounds() {
        player.seek(3000); // Seeking before starting playback
        assertEquals(3000, player.getPositionMs());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.next()); // No next track
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertFalse(player.previous()); // No previous track
        assertEquals(0, player.getCurrentIndex());
        player.seek(-1);
        assertEquals(0, player.getPositionMs());
        player.seek(6000); // Clamps to duration
        assertEquals(5000, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(150); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(-10); // Clamps to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(0, player.getEffectiveVolume());
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(30, player.getEffectiveVolume());
    }
}