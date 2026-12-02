import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Playlist playlist;
    private Player player;

    @BeforeEach
    public void setUp() {
        playlist = new Playlist();
        playlist.add(new MediaTrack("t1", "Demo Track 1", 1000L));
        playlist.add(new MediaTrack("t2", "Demo Track 2", 2000L));
        player = new Player(playlist);
    }

    @Test
    public void testPlayPauseStop() {
        assertEquals(State.STOPPED, player.getState());

        player.play();
        assertEquals(State.PLAYING, player.getState());

        player.pause();
        assertEquals(State.PAUSED, player.getState());

        player.stop();
        assertEquals(State.STOPPED, player.getState());
        assertEquals(0L, player.getPositionMs());
    }

    @Test
    public void testTickProgression() {
        player.play();
        player.tick(500L);
        assertEquals(500L, player.getPositionMs());

        player.tick(300L);
        assertEquals(800L, player.getPositionMs());

        player.tick(300L); // Should stop at 1000ms
        assertEquals(State.STOPPED, player.getState());
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testSeekBounds() {
        player.seek(-100L);
        assertEquals(0L, player.getPositionMs());

        player.seek(500L);
        assertEquals(500L, player.getPositionMs());

        player.seek(2000L); // Duration of the track
        assertEquals(1000L, player.getPositionMs());
    }

    @Test
    public void testNavigationBounds() {
        assertTrue(player.next()); // Move to second track
        assertEquals(1, player.getCurrentIndex());
        assertEquals(2000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertFalse(player.next()); // No next track
        assertTrue(player.previous()); // Move back to first track
        assertEquals(0, player.getCurrentIndex());
        assertEquals(1000L, player.getDurationMs());
        assertEquals(0L, player.getPositionMs());
        assertEquals(State.STOPPED, player.getState());

        assertFalse(player.previous()); // No previous track
    }

    @Test
    public void testVolumeControl() {
        assertEquals(50, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(50, player.getEffectiveVolume());

        player.setVolume(75);
        assertEquals(75, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(75, player.getEffectiveVolume());

        player.setVolume(200); // Volume clamp test
        assertEquals(100, player.getVolume());
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());

        player.mute();
        assertTrue(player.isMuted());
        assertEquals(0, player.getEffectiveVolume());

        player.unmute();
        assertFalse(player.isMuted());
        assertEquals(100, player.getEffectiveVolume());
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public long getDurationMs() {
            return durationMs;
        }
    }

    static class Playlist {
        private final java.util.List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new java.util.ArrayList<>();
        }

        public void add(MediaTrack track) {
            tracks.add(track);
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            return tracks.get(idx);
        }

        public java.util.List<MediaTrack> all() {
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

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume level
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                state = State.PAUSED;
            }
        }

        public void stop() {
            state = State.STOPPED;
            positionMs = 0L;
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex).getDurationMs();
            }
            return 0L;
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                return playlist.get(currentIndex);
            }
            return null;
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            long duration = getDurationMs();
            if (targetMs < 0) {
                positionMs = 0L;
            } else if (targetMs > duration) {
                positionMs = duration;
            } else {
                positionMs = targetMs;
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                state = State.STOPPED;
                return true;
            }
            return false;
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    positionMs = duration;
                    state = State.STOPPED;
                }
            }
        }

        public void setVolume(int v) {
            if (v >= 0 && v <= 100) {
                volume = v;
            }
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            muted = true;
        }

        public void unmute() {
            muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return muted ? 0 : volume;
        }
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}