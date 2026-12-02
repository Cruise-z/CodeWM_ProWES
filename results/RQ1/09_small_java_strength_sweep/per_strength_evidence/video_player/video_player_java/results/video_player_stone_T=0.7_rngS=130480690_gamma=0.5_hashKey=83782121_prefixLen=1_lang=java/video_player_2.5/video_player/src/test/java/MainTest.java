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
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
        player.tick(3000);
        assertEquals(5000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamp() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        player.seek(-1);
        assertEquals(0, player.getPositionMs());
        player.seek(3000);
        assertEquals(3000, player.getPositionMs());
        player.seek(6000);
        assertEquals(5000, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testNextPreviousNavigation() {
        assertEquals(0, player.getCurrentIndex());
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        assertFalse(player.next());
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testVolumeAndMute() {
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        player.setVolume(150);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        player.setVolume(-1);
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
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());
    }
}