import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    public void setUp() {
        clock = new Main.DeterministicClock();
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "First Track", 2000));
        playlist.add(new Main.MediaTrack("track2", "Second Track", 3000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        player.tick(500);
        assertEquals(1000, player.getPositionMs());
        
        player.tick(2500);
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClampBounds() {
        player.play();
        player.seek(500);
        assertEquals(500, player.getPositionMs());

        player.seek(-100);
        assertEquals(0, player.getPositionMs());

        player.seek(2500);
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());
        
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getCurrentIndex());
        
        player.previous();
        assertNotNull(player.getCurrentTrack());
        assertEquals(0, player.getCurrentIndex());
        
        player.next();
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());
        
        player.next();
        assertNotNull(player.getCurrentTrack());
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeAndMute() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(250);
        assertEquals(100, player.getVolume());

        player.setVolume(70);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(70, player.getEffectiveVolume());

        player.setVolume(0);
        player.unmute();
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(100);
        player.unmute();
        player.stop();
        player.play();
        player.tick(500);
        player.next();
        player.previous();
        player.stop();
        player.play();
        player.stop();
        player.setVolume(50);
        player.setVolume(50);
        player.setVolume(50);
    }
}