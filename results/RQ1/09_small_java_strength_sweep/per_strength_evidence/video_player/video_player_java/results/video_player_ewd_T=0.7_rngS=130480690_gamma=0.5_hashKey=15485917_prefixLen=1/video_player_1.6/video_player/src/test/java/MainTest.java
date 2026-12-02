import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainDemoWiring() {
        // This test checks that Main.main runs without side effects and returns cleanly
        Main.main(new String[]{});
        // Since there are no assertions here, we're simply verifying that the method completes successfully
    }

    @Test
    public void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.tick(1500);
        assertEquals(3000, player.getPositionMs()); // End of track 1
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, player.getPositionMs());

        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1000);
        assertEquals(1000, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        player.seek(-1);
        assertEquals(0, player.getPositionMs());

        player.seek(3000);
        assertEquals(3000, player.getPositionMs());

        player.seek(5000);
        assertEquals(3000, player.getPositionMs()); // Clamped to duration of track 1

        player.next();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        assertFalse(player.previous()); // Cannot go previous from first track

        player.next();
        assertTrue(player.next()); // Can go next to second track
        assertFalse(player.next()); // Cannot go next from last track

        player.previous();
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        player.setVolume(-1);
        assertEquals(0, player.getVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());

        player.setVolume(150);
        assertEquals(100, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}