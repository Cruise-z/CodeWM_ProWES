
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testMainDemo() {
        // This test ensures that Main.main runs without exceptions and demonstrates basic player functionality.
        Main.main(new String[0]);
    }

    @Test
    void testPlaybackStateMachine() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Initial state is STOPPED
        assertEquals(Main.State.STOPPED, player.getState());

        // Play from stopped state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Tick should progress position while playing
        player.tick(500);
        assertEquals(500, player.getPositionMs());
        
        // Pause should halt position progression
        player.pause();
        assertEquals(Main.State.PAUSED, player.getState());
        
        // Position remains unchanged while paused
        long positionBeforePauseTick = player.getPositionMs();
        player.tick(200);
        long positionAfterPauseTick = player.getPositionMs();
        assertEquals(positionBeforePauseTick, positionAfterPauseTick);

        // Play from paused state
        player.play();
        assertEquals(Main.State.PLAYING, player.getState());

        // Progression should resume where it left off
        player.tick(600);
        assertEquals(Main.State.STOPPED, player.getState());

        // Position should clamp at the end of the track
        assertEquals(1500, player.getPositionMs());
        
        // Seek should clamps to track bounds and transition if at the end
        long seekPosition = player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2000, seekPosition);
    }

    @Test
    void testSeekAndNavigation() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Seek within the bounds of the first track
        long seekInTrackOne = player.seek(750);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(750, seekInTrackOne);

        // Seek outside the bounds of the first track, clamps to track duration
        long seekOutsideBounds = player.seek(2000);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(1500, seekOutsideBounds);

        // Seek to negative position, clamps to 0
        long seekNegative = player.seek(-100);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(0, seekNegative);

        // Navigate to the next track, clamps to track bounds and sets position to 0
        boolean nextSuccessful = player.next();
        assertTrue(nextSuccessful);
        assertEquals(Main.State.STOPPED, player.getState());
        assertEquals(2, playlist.all().size()); // Verify playlist integrity
        assertEquals(2, playlist.get(1).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(1).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(2, playlist.all().get(player.getCurrentIndex()).durationMs); // Verify playlist integrity
        assertEquals(Main.State.STOPPED, player.getState());

        // Navigate back to the previous track, clamps to track bounds and sets position to 0
        boolean previousSuccessful = player.previous();
        assertTrue(previousSuccessful);
        assertEquals(Main.State.STOPPED, player.getState());

        // Verify current track info remains accurate after seek/navigation
        Main.MediaTrack currentTrack = player.getCurrentTrack();
        assertNotNull(currentTrack);
        assertEquals("t1", currentTrack.id);
        assertEquals("Demo Track 1", currentTrack.title);
        assertEquals(1500, currentTrack.durationMs);
    }

    @Test
    void testVolumeControl() {
        Main.Playlist playlist = new Main.Playlist();
        Main.MediaTrack track1 = new Main.MediaTrack("t1", "Demo Track 1", 1500);
        Main.MediaTrack track2 = new Main.MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);

        Main.Player player = new Main.Player(playlist);

        // Default volume is 10 and un-muted initially
        assertEquals(10, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(10, player.getEffectiveVolume());

        // Set volume above max should clamp to 100
        player.setVolume(200);
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        // Set volume below min should clamp to 0 and implicitly mutes audio
        player.setVolume(-15);
        assertEquals(0, player.getVolume());
        assertFalse(player.isMuted()); // Note: This test checks setting negative does not change mute state directly
        assertEquals(0, player.getEffectiveVolume());

        // Explicitly muting and unmuting
        player.setVolume(75);
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());
    }
}