
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 42000)); // 42 seconds
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 60000)); // 60 seconds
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
    }

    @Test
    public void testTickDrivenProgression() {
        player.play();
        player.tick(5000); // 5 seconds
        assertEquals(5000L, player.getPositionMs());
        player.tick(60000); // 60 seconds
        assertEquals(65000L, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop due to track end
    }

    @Test
    public void testSeekFunctionality() {
        player.play();
        player.seek(60000); // 1 minute
        assertEquals(60000L, player.getPositionMs());
        player.seek(-1000); // below bound
        assertEquals(0L, player.getPositionMs());
        player.seek(61000); // above bound
        assertEquals(60000L, player.getPositionMs());
    }

    @Test
    public void testNavigationFunctionality() {
        player.next();
        assertEquals(1, player.getCurrentIndex());
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertFalse(player.previous()); // Cannot go previous from beginning
        player.setVolume(60);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertEquals(60, player.getEffectiveVolume());
    }

    @Test
    public void testBoundaryConditionHandling() {
        player.setVolume(150); // above bounds
        assertEquals(100, player.getVolume());
        player.setVolume(-10); // below bounds
        assertEquals(0, player.getVolume());
        player.tick(-1000); // negative tick
        assertEquals(0L, player.getPositionMs());
        player.seek(65000); // beyond track duration
        assertEquals(60000L, player.getPositionMs());
        player.next();
        assertEquals(1, player.getCurrentIndex());
        player.setVolume(60);
        player.setVolume(60); // setVolume without side-effect
        assertEquals(60, player.getVolume());
        player.setVolume(60); // redundant volume change has no additional effect
        assertEquals(60, player.getVolume());
    }
}