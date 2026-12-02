import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 3000));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 4000));
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs());

        player.pause();
        assertEquals(State.PAUSED, player.getState());
        player.tick(1000);
        assertEquals(1000, player.getPositionMs()); // Position should not change while paused

        player.play();
        assertEquals(State.PLAYING, player.getState());
        player.tick(1000);
        assertEquals(2000, player.getPositionMs());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeek() {
        player.play();
        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.seek(2000);
        assertEquals(2000, player.getPositionMs());

        player.seek(-1000);
        assertEquals(0, player.getPositionMs());

        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Duration of track t1 is 3000ms
    }

    @Test
    public void testNavigation() {
        player.next();
        assertEquals(1, player.getCurrentIndex());
        assertEquals("Demo Track 2", player.getCurrentTrack().getTitle());

        player.previous();
        assertEquals(0, player.getCurrentIndex());
        assertEquals("Demo Track 1", player.getCurrentTrack().getTitle());

        assertFalse(player.previous()); // Should not go below 0
        assertEquals(0, player.getCurrentIndex());

        player.next();
        player.next();
        assertFalse(player.next()); // Should not go beyond playlist size
        assertEquals(1, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}