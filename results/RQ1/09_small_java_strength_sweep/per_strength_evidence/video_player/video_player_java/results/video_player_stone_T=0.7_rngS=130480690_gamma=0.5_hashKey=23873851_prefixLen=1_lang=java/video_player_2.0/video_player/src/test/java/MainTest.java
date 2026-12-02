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
        playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("track1", "Demo Track 1", 2000));
        playlist.add(new Main.MediaTrack("track2", "Demo Track 2", 3000));
        player = new Main.Player(playlist);
        clock = new Main.DeterministicClock();
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testTickProgression() {
        player.play();
        clock.advance(500);
        player.tick(clock.now());
        assertEquals(500, player.getPositionMs());
        clock.advance(2000);
        player.tick(clock.now());
        assertEquals(2000, player.getPositionMs());
        clock.advance(1000);
        player.tick(clock.now());
        assertEquals(2000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamp() {
        player.play();
        player.seek(2500);
        assertEquals(2000, player.getPositionMs());
        player.seek(-1000);
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testNextPreviousNavigation() {
        player.next();
        assertTrue(player.next());
        assertFalse(player.next());
        assertEquals(1, player.getCurrentIndex());
        player.previous();
        assertEquals(0, player.getCurrentIndex());
        player.previous();
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(200);
        assertEquals(100, player.getVolume());
        player.setVolume(-10);
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[]{});
        assertNotNull(player);
    }
}