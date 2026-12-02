import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {
    private Main.Player player;
    private Main.Playlist playlist;
    private Main.DeterministicClock clock;

    @BeforeEach
    void setUp() {
        playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("track001", "Track 1", 10000); // 10 sec
        Main.MediaTrack track2 = new Main.MediaTrack("track002", "Track 2", 15000); // 15 sec
        Main.MediaTrack track3 = new Main.MediaTrack("track003", "Track 3", 5000); // 5 sec
        playlist.add(track1);
        playlist.add(track2);
        playlist.add(track3);

        player = new Main.Player(playlist);
        clock = new Main.DeterministicClock();
    }

    @Test
    void testPlayPauseStop() {
        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
        assertEquals(10000, player.getDurationMs());
        assertEquals(playlist.get(0).title, player.getCurrentTrack().title);

        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertNull(player.getCurrentTrack());
    }

    @Test
    void testTickProgression() {
        player.play();
        assertEquals(0, player.getPositionMs());

        player.tick(5000);
        assertEquals(5000, player.getPositionMs());

        player.tick(5000);
        assertEquals(10000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(-1, player.getCurrentIndex());

        assertThrows(IllegalArgumentException.class, () -> player.tick(-1));
    }

    @Test
    void testSeekAndNavigationBounds() {
        player.seek(12500); // Should clamp to 10000 (end of track 1)
        assertEquals(10000, player.getPositionMs());
        assertEquals(playlist.get(0).title, player.getCurrentTrack().title);

        assertTrue(player.next()); // Should go to track 2
        assertEquals(playlist.get(1).title, player.getCurrentTrack().title);

        assertTrue(player.next()); // Should go to track 3
        assertEquals(playlist.get(2).title, player.getCurrentTrack().title);

        assertFalse(player.next()); // Should stay on track 3 and stop
        assertEquals(playlist.get(2).title, player.getCurrentTrack().title);

        assertFalse(player.previous()); // Should stay on track 3 and stop
        assertEquals(playlist.get(2).title, player.getCurrentTrack().title);

        assertTrue(player.previous()); // Should go to track 2
        assertEquals(playlist.get(1).title, player.getCurrentTrack().title);

        assertTrue(player.previous()); // Should go to track 1
        assertEquals(playlist.get(0).title, player.getCurrentTrack().title);

        assertFalse(player.previous()); // Should stay on track 1 and stop
        assertEquals(playlist.get(0).title, player.getCurrentTrack().title);

        assertThrows(IndexOutOfBoundsException.class, () -> playlist.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> playlist.get(playlist.size()));
    }

    @Test
    void testVolumeControlRules() {
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(123); // Should fail, volume out of range
        assertEquals(50, player.getVolume());
        assertEquals(50, player.getEffectiveVolume());

        assertThrows(IllegalArgumentException.class, () -> player.setVolume(123));

        player.setVolume(100); // Valid maximum volume
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }
}