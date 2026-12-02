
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
        playlist.add(new Main.MediaTrack("track1", "Sample Track 1", 5000));
        playlist.add(new Main.MediaTrack("track2", "Sample Track 2", 4000));
        player = new Main.Player(playlist);
    }

    @Test
    public void testRuntimeWiringAndEntry() {
        player.play();
        player.tick(2000); // 2 seconds of playback
        player.pause();
        player.tick(1000); // Additional second, but won't progress due to being paused

        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(2000, player.getPositionMs());

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.seek(6000); // Seek beyond track duration should clamp to track end
        assertEquals(5000, player.getPositionMs());

        player.next();       // Move to next track, which is track2
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());

        player.previous();   // Move back to track1
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlaybackStateMachine() {
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.tick(6000); // 6 seconds of playback, which surpasses track1 duration (5s)
        assertEquals(Main.State.STOPPED, player.getState()); // Should stop because track ended
    }

    @Test
    public void testSeekAndNavigationBounds() {
        player.seek(-1000); // Seek outside the lower bound
        assertEquals(0, player.getPositionMs());

        player.seek(6000); // Seek outside the upper bound
        assertEquals(5000, player.getPositionMs());

        player.next();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(1, player.getCurrentIndex());

        player.next();       // Attempt to move past the last track, which should fail
        assertFalse(player.next());

        player.previous();
        assertEquals(Main.State.PAUSED, player.getState());
        assertEquals(0, player.getCurrentIndex());

        player.previous();       // Attempt to move before the first track, which should fail
        assertFalse(player.previous());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(-10); // Set invalid low volume value
        assertEquals(0, player.getVolume());

        player.setVolume(110); // Set invalid high volume value
        assertEquals(100, player.getVolume());

        player.setVolume(50); // Set valid volume value
        assertEquals(50, player.getVolume());

        player.mute();       // Mute player
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        player.unmute();       // Unmute player
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}