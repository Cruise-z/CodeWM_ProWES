// src/test/java/MainTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class MainTest {

    private Main.MediaTrack track1;
    private Main.MediaTrack track2;
    private Main.Playlist playlist;
    private Main.Player player;

    @BeforeEach
    public void setUp() {
        track1 = new Main.MediaTrack("t1", "Demo 1", 1000L);
        track2 = new Main.MediaTrack("t2", "Demo 2", 2000L);

        playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Main.Player(playlist);
    }

    @Test
    public void testPlayAndTick() {
        player.play();
        assertEquals(Main.Player.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());

        player.tick(500L); // 500ms into the first track
        assertEquals(500L, player.getPositionMs());

        player.tick(600L); // 1100ms, end of the first track, auto-stop
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testNextTrack() {
        player.play();
        player.tick(1100L); // Move past the first track
        assertEquals(Main.Player.State.STOPPED, player.getState());

        player.next();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testPreviousTrack() {
        player.next(); // Go to the second track
        player.previous();
        assertEquals(Main.Player.State.STOPPED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testSeekWithinTrack() {
        player.play();
        player.tick(500L); // 500ms into the first track
        player.seek(200L); // Seek to 200ms
        assertEquals(200L, player.getPositionMs());
    }

    @Test
    public void testSeekToEndOfTrack() {
        player.play();
        player.tick(500L); // 500ms into the first track
        player.seek(1100L); // Seek to beyond end, auto-stop
        assertEquals(Main.Player.State.STOPPED, player.getState());
    }

    @Test
    public void testSetVolume() {
        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(110); // Above maximum
        assertEquals(100, player.getVolume());

        player.setVolume(-1); // Below minimum
        assertEquals(0, player.getVolume());
    }

    @Test
    public void testMuteUnmute() {
        player.setVolume(50);
        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true but was false");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Expected false but was true");
        }
    }
}