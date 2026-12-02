
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testPlayerStateTransitions() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);

        assertEquals(Main.State.STOPPED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());
        player.stop();
        assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testPlayerTickProgression() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.play();

        player.tick(500);
        assertEquals(500, player.getPositionMs());

        player.tick(600);
        assertEquals(1000, player.getPositionMs()); // Clamped at duration
        assertEquals(Main.State.STOPPED, player.getState()); // Auto-stopped at end-of-track
    }

    @Test
    public void testPlayerSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 1500);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        assertEquals(-1, player.getCurrentIndex());
        assertEquals(null, player.getCurrentTrack());

        player.play();
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());

        assertEquals(0, player.seek(750));
        assertEquals(750, player.getPositionMs());

        assertEquals(0, player.seek(-100)); // Clamp to 0
        assertEquals(0, player.getPositionMs());

        assertEquals(1000, player.seek(1500)); // Clamp to duration
        assertEquals(1000, player.getPositionMs());

        assertEquals(true, player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        assertEquals(true, player.previous());
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        assertEquals(false, player.previous()); // Cannot go below first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(track1, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        assertEquals(false, player.next());
        assertEquals(false, player.next());
        assertEquals(1, player.getCurrentIndex());
        assertEquals(track2, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());

        assertEquals(true, player.next());
        assertEquals(2, player.getCurrentIndex());
        assertEquals(null, player.getCurrentTrack());
        assertEquals(0, player.getPositionMs());
    }

    @Test
    public void testPlayerVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.Player player = new Main.Player(playlist);

        assertEquals(50, player.getVolume()); // Default volume
        assertEquals(50, player.getEffectiveVolume()); // Unmuted

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(101); // Clamp to 100
        assertEquals(100, player.getVolume());
        assertEquals(100, player.getEffectiveVolume());

        player.setVolume(-10); // Clamp to 0
        assertEquals(0, player.getVolume());
        assertEquals(0, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertEquals(true, player.isMuted());
        assertEquals(0, player.getEffectiveVolume()); // Muted

        player.setVolume(95);
        assertEquals(95, player.getVolume());
        assertEquals(0, player.getEffectiveVolume()); // Still muted

        player.unmute();
        assertEquals(false, player.isMuted());
        assertEquals(95, player.getEffectiveVolume()); // Unmuted again
    }
}