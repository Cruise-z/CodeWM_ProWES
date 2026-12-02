import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDeterministicRun() {
        // This test ensures that Main.main runs without side effects and returns cleanly
        Main.main(new String[]{}); // No assertion needed as the method should simply execute without exceptions
    }

    @Test
    void testPlaybackStateMachine() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);

        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        assertEquals(0L, player.getPositionMs());

        player.tick(500);
        assertEquals(500L, player.getPositionMs());

        player.tick(500);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        player.tick(2000);
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
        assertEquals.track2, player.getCurrentTrack());
    }

    @Test
    void testSeekAndNavigation() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);

        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        assertEquals(0L, player.seek(500L));
        assertEquals(500L, player.getPlayerPositionMs());

        assertEquals(0L, player.seek(-100L));
        assertEquals(0L, player.getPlayerPositionMs());

        assertEquals(0L, player.seek(2000L));
        assertEquals(1000L, player.getPlayerPositionMs()); // Clamps to track1.durationMs

        assertTrue(player.next());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPlayerPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        assertTrue(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPlayerPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        assertFalse(player.previous());
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0L, player.getPlayerPositionMs());
        assertEquals(track1, player.getCurrentTrack());
    }

    @Test
    void testVolumeControl() {
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.Playlist playlist = new Main.Playlist();
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(150); // Clamps to 100
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamps to 0
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(50);
        player.mute();
        assertEquals(0, player.getEffectiveVolume());
        assertTrue(player.isMuted());

        player.unmute();
        assertEquals(50, player.getEffectiveVolume());
        assertFalse(player.isMuted());
    }
}