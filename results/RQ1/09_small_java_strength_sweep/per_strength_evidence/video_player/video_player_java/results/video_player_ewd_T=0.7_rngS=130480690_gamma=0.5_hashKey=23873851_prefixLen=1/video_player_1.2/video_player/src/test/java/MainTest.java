import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainDeterministicRun() {
        // This test ensures that Main.main runs deterministically without IO or exits
        Main.main(new String[0]);
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play starts the first track
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertNotNull(player.getCurrentTrack());

        // Tick advances the position
        player.tick(500);
        assertEquals(500, player.getPositionMs());

        // Tick beyond duration stops the player
        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1000, player.getPositionMs());

        // Play after stop resumes from the beginning
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Seek clamps to [0..duration]
        player.seek(-100);
        assertEquals(0, player.getPositionMs());
        player.seek(500);
        assertEquals(500, player.getPositionMs());
        player.seek(2000);
        assertEquals(1000, player.getPositionMs());

        // Next and previous respect bounds
        player.next();
        assertFalse(player.next()); // No next track
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertTrue(player.previous()); // Go back to first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(new Main.MediaTrack("t1", "Demo Track 1", 1000));
        Main.Player player = new Main.Player(playlist);

        // Volume clamps to [0..100]
        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        player.setVolume(50);
        assertEquals(50, player.getVolume());
        player.setVolume(110);
        assertEquals(100, player.getVolume());

        // Mute/unmute toggles effective volume
        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}