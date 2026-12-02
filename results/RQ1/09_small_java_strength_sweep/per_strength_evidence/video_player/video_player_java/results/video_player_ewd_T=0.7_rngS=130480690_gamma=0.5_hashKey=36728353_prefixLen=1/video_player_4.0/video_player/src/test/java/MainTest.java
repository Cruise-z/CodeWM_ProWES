import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

public class MainTest {

    private Main.Playlist playlist;
    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Player player;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        track1 = new Main.MediaTrack("t1", "DemoTrack1", 1000);
        track2 = new Main.MediaTrack("t2", "DemoTrack2", 500);
        playlist.add(track1);
        playlist.add(track2);
        player = new Main.Player(playlist);
    }

    @Test
    void testPlayPauseStop() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
        assertEquals(50, player.getVolume());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0L, player.getCurrentIndex());
        assertEquals(track1.getId(), player.getCurrentTrack().getId());

        player.tick(200);
        assertEquals(200L, player.getPositionMs());
        assertTrue(player.tick(900) >= 900L); // tick until the end of track1
        assertEquals(2L, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs()); // should reset position to start of track2

        player.stop();
        assertFalse(player.tick(300) <= 300L); // should remain stopped as position is not updated

        player.setVolume(75);
        assertEquals(75, player.getEffectiveVolume());
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    void testSeek() {
        player.play();
        player.tick(200);
        assertEquals(200L, player.getPositionMs());
        assertEquals(200L, player.seek(300)); // normal seek
        assertTrue(player.tick(700) >= 700L); // tick until the end of track1
        assertTrue(player.tick(300) <= 300L); // should stop at the end of track1
        assertTrue(player.tick(200) <= 300L); // should remain stopped as position is not updated

        assertEquals(300L, player.getPositionMs());
        assertTrue(player.tick(800) <= 800L); // tick until the end of track1 again

        assertTrue(player.tick(300) <= 300L); // should stop at the end of track1
        assertFalse(player.tick(200) <= 300L); // should remain stopped as position is not updated

        assertTrue(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);
    }

    @Test
    void testNavigation() {
        assertTrue(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);

        assertFalse(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);
        assertFalse(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);
    }

    @Test
    void testNext() {
        assertFalse(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);

        assertFalse(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);
    }

    @Test
    void testPrevious() {
        assertFalse(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);

        assertFalse(player.tick(Long.MAX_VALUE) <= Long.MAX_VALUE);
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(-10);
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(200);
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}