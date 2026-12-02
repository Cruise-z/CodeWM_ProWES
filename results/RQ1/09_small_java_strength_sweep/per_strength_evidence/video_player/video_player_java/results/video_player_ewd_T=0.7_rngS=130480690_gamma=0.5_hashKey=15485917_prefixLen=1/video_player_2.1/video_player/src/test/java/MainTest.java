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

        player.tick(1500);
        assertEquals(1500, player.getPositionMs());

        player.tick(2000);
        assertEquals(3000, player.getPositionMs()); // Position clamped to track duration
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end-of-track

        player.next();
        player.play();
        player.tick(2000);
        assertEquals(2000, player.getPositionMs());
    }

    @Test
    public void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 4000);

        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        long seekPosition = player.seek(1500);
        assertEquals(1500, seekPosition);

        seekPosition = player.seek(-1000);
        assertEquals(0, seekPosition);

        seekPosition = player.seek(4000);
        assertEquals(3000, seekPosition); // Clamped to duration of the current track

        boolean nextTrackSuccess = player.next();
        assertTrue(nextTrackSuccess);
        assertEquals(1, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        boolean previousTrackSuccess = player.previous();
        assertTrue(previousTrackSuccess);
        assertEquals(0, player.getCurrentIndex());
        assertEquals(0, player.getPositionMs());
        assertEquals(Main.State.STOPPED, player.getState());

        boolean previousTrackFail = player.previous();
        assertFalse(previousTrackFail);
        assertEquals(0, player.getCurrentIndex());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 3000);

        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(120);
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10);
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }

    @Test
    public void testMainDemo() {
        Main.main(new String[]{}); // Ensure the demo runs without errors
        // Since the demo does not modify any global state or return values, we just check it runs
        assertTrue(true, "Main.demo completed without errors");
    }
}