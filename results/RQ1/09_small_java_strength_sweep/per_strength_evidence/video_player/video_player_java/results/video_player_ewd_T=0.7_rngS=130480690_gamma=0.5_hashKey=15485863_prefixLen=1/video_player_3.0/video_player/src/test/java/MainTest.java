import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testPlayerStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        Assertions.assertEquals(Main.State.STOPPED, player.getState());

        player.play();
        Assertions.assertEquals(Main.State.PLAYING, player.getState());

        player.tick(500);
        Assertions.assertEquals(500, player.getPositionMs());
        Assertions.assertEquals(Main.State.PLAYING, player.getState());

        player.tick(600);
        Assertions.assertEquals(1000, player.getPositionMs());
        Assertions.assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testSeekAndNavigationBounds() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);
        player.play();

        player.seek(500);
        Assertions.assertEquals(500, player.getPositionMs());

        player.seek(-1);
        Assertions.assertEquals(0, player.getPositionMs());

        player.seek(1500);
        Assertions.assertEquals(1000, player.getPositionMs());

        player.next();
        Assertions.assertEquals(2, player.getCurrentIndex());
        Assertions.assertEquals(0, player.getPositionMs());
        Assertions.assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        Assertions.assertEquals(1, player.getCurrentIndex());
        Assertions.assertEquals(0, player.getPositionMs());
        Assertions.assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        Assertions.assertEquals(0, player.getCurrentIndex());
        Assertions.assertEquals(0, player.getPositionMs());
        Assertions.assertEquals(Main.State.STOPPED, player.getState());

        player.previous();
        Assertions.assertEquals(0, player.getCurrentIndex());
        Assertions.assertEquals(0, player.getPositionMs());
        Assertions.assertEquals(Main.State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1000);
        playlist.add(track1);

        Main.Player player = new Main.Player(playlist);
        player.setVolume(50);
        Assertions.assertEquals(50, player.getVolume());

        player.setVolume(-1);
        Assertions.assertEquals(0, player.getVolume());

        player.setVolume(110);
        Assertions.assertEquals(100, player.getVolume());

        player.mute();
        Assertions.assertTrue(player.isMuted());
        Assertions.assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        Assertions.assertFalse(player.isMuted());
        Assertions.assertEquals(100, player.getEffectiveVolume());
    }

    @Test
    public void testMainEntryPoint() {
        Main.main(new String[]{});
        // Since the main method returns cleanly and no side effects are allowed, we just check that it doesn't throw
        Assertions.assertTrue(true);
    }
}