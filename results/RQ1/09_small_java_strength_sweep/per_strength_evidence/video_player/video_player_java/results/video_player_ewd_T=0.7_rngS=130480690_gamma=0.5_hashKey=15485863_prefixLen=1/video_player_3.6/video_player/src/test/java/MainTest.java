import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private Player player;
    private MediaTrack track1;
    private MediaTrack track2;

    @BeforeEach
    public void setUp() {
        track1 = new MediaTrack("t1", "Demo", 1000L);
        track2 = new MediaTrack("t2", "Second Track", 1500L);

        Playlist playlist = new Playlist();
        playlist.add(track1);
        playlist.add(track2);

        player = new Player(playlist);
    }

    @Test
    public void testPlayAndTick() {
        player.play();
        assertEquals(State.PLAYING, player.getState());
        
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());
        
        player.tick(600L); // This should advance the position past the track duration, leading to auto-stop
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testSeekClamping() {
        player.play();
        
        player.seek(-100L); // Seek below 0
        assertEquals(0L, player.getPositionMs());
        
        player.tick(1000L); // Move to the end of track1
        player.seek(2000L); // Seek above durationMs of track1 (should clamp to track1's durationMs)
        assertEquals(track1.getDurationMs(), player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        player.play();
        
        assertTrue(player.next());
        assertEquals(1, player.getCurrentIndex());
        
        assertFalse(player.next()); // Attempting to navigate beyond the last track
        assertEquals(State.STOPPED, player.getState());
        
        assertTrue(player.previous());
        assertEquals(0, player.getCurrentIndex());
        
        assertFalse(player.previous()); // Attempting to navigate before the first track
        assertEquals(State.STOPPED, player.getState());
    }

    @Test
    public void testVolumeControl() {
        player.setVolume(-10); // Volume below 0
        assertEquals(0, player.getVolume());

        player.setVolume(110); // Volume above 100
        assertEquals(100, player.getVolume());

        player.setVolume(50);
        assertEquals(50, player.getVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs > 0 ? durationMs : 0L;
        }

        String getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        long getDurationMs() {
            return durationMs;
        }
    }

    static class Playlist {
        private final List<MediaTrack> tracks;

        Playlist() {
            this.tracks = new java.util.ArrayList<>();
        }

        void add(MediaTrack track) {
            if (track != null) {
                tracks.add(track);
            }
        }

        int size() {
            return tracks.size();
        }

        MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
        }

        List<MediaTrack> all() {
            return new java.util.ArrayList<>(tracks);
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        Player(Playlist playlist) {
            this.playlist = playlist != null ? playlist : new Playlist();
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;
            this.muted = false;
        }

        State getState() {
            return state;
        }

        void play() {
            if (currentIndex == -1 && playlist.size() > 0) {
                currentIndex = 0;
            }
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                state = State.PLAYING;
            }
        }

        void pause() {
            state = State.PAUSED;
        }

        void stop() {
            state = State.STOPPED;
            positionMs = 0L;
        }

        long getPositionMs() {
            return positionMs;
        }

        long getDurationMs() {
            MediaTrack track = getCurrentTrack();
            return track != null ? track.getDurationMs() : 0L;
        }

        MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        int getCurrentIndex() {
            return currentIndex;
        }

        long seek(long targetMs) {
            long duration = getDurationMs();
            targetMs = Math.max(0, Math.min(targetMs, duration));
            positionMs = targetMs;
            return positionMs;
        }

        boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                resetPlaybackState();
                return true;
            }
            stop();
            return false;
        }

        boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                resetPlaybackState();
                return true;
            }
            stop();
            return false;
        }

        void tick(long deltaMs) {
            if (state == State.PLAYING && currentIndex >= 0 && currentIndex < playlist.size()) {
                MediaTrack track = playlist.get(currentIndex);
                long newPosition = positionMs + deltaMs;
                if (newPosition >= track.getDurationMs()) {
                    positionMs = track.getDurationMs();
                    if (!next()) {
                        stop();
                    }
                } else {
                    positionMs = newPosition;
                }
            }
        }

        void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100));
        }

        int getVolume() {
            return volume;
        }

        void mute() {
            muted = true;
        }

        void unmute() {
            muted = false;
        }

        boolean isMuted() {
            return muted;
        }

        int getEffectiveVolume() {
            return isMuted() ? 0 : volume;
        }

        private void resetPlaybackState() {
            state = State.STOPPED;
            positionMs = 0L;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}