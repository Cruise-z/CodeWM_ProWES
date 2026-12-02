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
        assertEquals(0L, player.getPositionMs());
        assertEquals(0L, player.getCurrentIndex());
        assertTrue(player.next());
        assertEquals(1L, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(0L, player.getCurrentIndex());
        assertFalse(player.previous());
        assertEquals(0L, player.getCurrentIndex());
        assertFalse(player.currentTrackEquals(track2));
        assertTrue(player.currentTrackEquals(track1));
    }

    @Test
    void testTickProgressionClamp() {
        player.play();
        player.tick(200);
        assertEquals(200L, player.getPositionMs());
        player.tick(900);
        assertEquals(1000L, player.getPositionMs());
        assertFalse(player.currentTrackEquals(track1));
        assertTrue(player.currentTrackEquals(track2));
        assertTrue(player.isStoppedOrNoTracksAvailable());
        assertFalse(player.tickAllowed(200)); // Stopped, cannot tick
    }

    @Test
    void testSeekBounds() {
        player.play();
        assertEquals(1000L, player.getDurationMs());
        long positionAfterSeek = player.seek(-200L); // Under bounds
        assertEquals(0L, positionAfterSeek);
        assertTrue(player.tickAllowed(200)); // Playing and can tick
        positionAfterSeek = player.seek(2000L); // Above bounds
        assertTrue(player.isStoppedOrNoTracksAvailable());
        assertFalse(player.tickAllowed(200)); // Stopped, cannot tick
    }

    @Test
    void testNavigationBounds() {
        assertFalse(player.currentTrackEquals(track1));
        assertTrue(player.currentTrackEquals(track1));
        assertFalse(player.currentTrackEquals(track2));

        assertTrue(player.next()); // Move to track2
        assertFalse(player.currentTrackEquals(track1));
        assertTrue(player.currentTrackEquals(track2));

        assertFalse(player.next()); // No next, stay stopped at the last
        assertFalse(player.tickAllowed(200)); // Stopped, cannot tick

        assertTrue(player.previous()); // Move to track1
        assertTrue(player.currentTrackEquals(track1));

        assertFalse(player.previous()); // Already at the beginning
    }

    @Test
    void testVolumeAndMute() {
        player.setVolume(75);
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        assertEquals(75, player.getVolume());

        player.setVolume(999); // Above upper bound
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
        assertEquals(100, player.getVolume());

        player.setVolume(-999); // Under lower bound
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertEquals(0, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.tickAllowed(200)); // Stopped, cannot tick

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());
        assertFalse(player.tickAllowed(200)); // Stopped, cannot tick

        player.setVolume(75);
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
        assertTrue(player.tickAllowed(200)); // Playing and can tick
    }


    private boolean tickAllowed(long deltaMs) {
        return player.getState() != Main.State.STOPPED || player.all().size() > 0;
    }

    private boolean isStoppedOrNoTracksAvailable() {
        return player.getState() == Main.State.STOPPED || player.all().size() == 0;
    }

    private boolean currentTrackEquals(Main.MediaTrack track) {
        return player.getCurrentTrack().getTitle().equals(track.getTitle());
    }


}

// Utility Methods for Tests
class TestUtility {

    /**
     * Helper method to check if the player's current state allows ticking.
     */
    boolean canTick(Main.Player player) {
        return player.getState() != Main.State.STOPPED || player.all().size() > 0;
    }

    /**
     * Helper method to check if the player is in a stopped state.
     */
    boolean isPlayerStopped(Main.Player player) {
        return player.getState() == Main.State.STOPPED;
    }


}

// End of MainTest.java