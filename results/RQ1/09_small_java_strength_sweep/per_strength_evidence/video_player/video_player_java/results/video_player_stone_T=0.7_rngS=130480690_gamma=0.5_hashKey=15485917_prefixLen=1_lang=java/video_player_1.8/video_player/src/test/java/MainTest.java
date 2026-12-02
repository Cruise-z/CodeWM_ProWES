import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testPlayAndTick() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        player.tick(1500);  // Halfway through track 1
        assertEquals(1500, player.getPositionMs());
        assertEquals(track1, player.getCurrentTrack());

        player.tick(1500);  // End of track 1
        assertEquals(3000, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        player.next();
        player.tick(2000);  // Two seconds into track 2
        assertEquals(2000, player.getPositionMs());
        assertEquals(track2, player.getCurrentTrack());

        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.seek(-1000);  // Seek before start
        assertEquals(0, player.getPositionMs());

        player.seek(1500);  // Seek halfway
        assertEquals(1500, player.getPositionMs());

        player.seek(4000);  // Seek beyond duration
        assertEquals(3000, player.getPositionMs());  // Clamped to duration of track1

        player.next();
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());  // Position reset on next

        player.previous();
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());  // Position reset on previous

        player.previous();  // Already at first track
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());  // No change

        player.next();
        player.next();  // Already at last track
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());  // No change
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(150);  // Volume too high
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);  // Volume too low
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntry() {
        Main.main(new String[0]);
        // This test ensures that Main.main runs without errors and returns cleanly.
        // Since Main.main does not perform any assertions or return values, we just call it.
    }
}