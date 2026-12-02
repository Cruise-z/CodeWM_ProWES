import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        Playlist playlist = new Playlist();
        track1 = new MediaTrack("t1", "Demo Track 1", 1000L);
        track2 = new MediaTrack("t2", "Demo Track 2", 2000L);
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.pause();
        assertEquals(State.PAUSED, player.getState());

        player.tick(100L);
        assertEquals(500L, player.getPositionMs()); // Time does not advance while paused

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());   // Position is reset to 0
    }

    @Test
    public void testTickWithEndOfTrack() {
        player.play();
        player.tick(1100L); // Exceeds track duration
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.seek(-1L); // Seeking below 0
        assertEquals(0L, player.getPositionMs());

        player.seek(1100L); // Seeking beyond duration
        assertEquals(1000L, player.getPositionMs());

        player.seek(500L); // Valid seek
        assertEquals(500L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertFalse(player.previous()); // Previous on first track
        assertEquals(0, player.getCurrentIndex());

        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());

        assertFalse(player.next()); // Next on last track
        assertEquals(1, player.getCurrentIndex());

        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());

        player.stop();
        assertFalse(player.next());
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeMuteUnmute() {
        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(110); // Clamping above 100
        assertEquals(100, player.getVolume());

        player.setVolume(-10); // Clamping below 0
        assertEquals(0, player.getVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75); // Effective volume still 0 while muted
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertEquals(75, player.getEffectiveVolume());
    }
}