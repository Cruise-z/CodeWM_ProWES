import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {
    private Player player;
    private Playlist playlist;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    void setUp() {
        track1 = new Main.MediaTrack("1", "Track 1", 10000);
        track2 = new Main.MediaTrack("2", "Track 2", 15000);
        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStopStateMachine() {
        assertEquals(State.STOPPED, player.getState());

        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.pause();
        assertEquals(State.PAUSED, player.getState());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testTickDrivenProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());

        player.tick(5000);
        assertEquals(5000, player.getPositionMs());

        player.tick(5000);
        assertEquals(10000, player.getPositionMs());

        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    void testSeekClampBounds() {
        player.play();

        assertEquals(10000, player.seek(-1));
        assertEquals(0, player.getPositionMs());

        assertEquals(10000, player.seek(20000));
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(10000, player.seek(5000));
        assertEquals(5000, player.getPositionMs());
    }

    @Test
    void testNextPreviousNavigationBounds() {
        assertEquals(false, player.previous()); // Should fail, nothing playing yet
        assertEquals(-1, player.getCurrentIndex());

        player.play();
        assertEquals(1, player.getCurrentIndex());

        assertEquals(true, player.next());
        assertEquals(1, player.getCurrentIndex());

        assertEquals(false, player.next()); // Should fail, reached end of playlist

        assertEquals(true, player.previous());
        assertEquals(0, player.getCurrentIndex());

        assertEquals(false, player.previous()); // Should fail, reached start of playlist
    }

    @Test
    void testVolumeMuteUnmute() {
        assertEquals(50, player.getVolume());
        assertEquals(false, player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(120); // Clamps volume to max 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(30);
        assertEquals(30, player.getVolume());
        assertEquals(30, player.getEffectiveVolume());

        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(30, player.getEffectiveVolume());
    }
}