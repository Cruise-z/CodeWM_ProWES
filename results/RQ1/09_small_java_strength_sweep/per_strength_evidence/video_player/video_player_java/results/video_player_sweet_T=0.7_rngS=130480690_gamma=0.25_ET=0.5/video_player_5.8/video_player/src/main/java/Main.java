import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Bootstrap demo player with one track, play, progress with ticks, and stop
        Playlist playlist = new Playlist();
        MediaTrack track = new MediaTrack("t1", "Demo", 1000);
        playlist.add(track);

        Player player = new Player(playlist);
        player.play();
        player.tick(500);
        player.stop();
    }

    enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }

    static class MediaTrack {
        private final String id;
        private final String title;
        private final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            this.id = id;
            this.title = title;
            this.durationMs = Math.max(0, durationMs); // Ensure duration is non-negative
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
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
        }

        public void add(MediaTrack t) {
            if (t != null) {
                tracks.add(t);
            }
        }

        public int size() {
            return tracks.size();
        }

        public MediaTrack get(int idx) {
            if (idx >= 0 && idx < tracks.size()) {
                return tracks.get(idx);
            }
            return null;
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0L;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0L;
        }

        public long advance(long deltaMs) {
            nowMs += Math.max(0, deltaMs); // Advance forward, clamping non-negative deltas
            return nowMs;
        }
    }

    static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist pl) {
            this.playlist = pl;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50; // Default volume is medium
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentState().getDurationMs() > 0 && currentIndex >= 0 && currentIndex < playlist.size()) {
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
            MediaTrack currentTrack = getCurrentTrack();
            return currentTrack != null ? currentTrack.getDurationMs() : 0L;
        }

        public MediaTrack getCurrentTrack() {
            return playlist.get(currentIndex);
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            MediaTrack currentTrack = getCurrentTrack();
            if (currentTrack != null) {
                // Clamp to bounds and only allow positive values
                this.positionMs = Math.max(0, Math.min(targetMs, currentTrack.getDurationMs()));
                // If seeking beyond or to exact duration length
                if (currentTrack.getDurationMs() <= positionMs) {
                    positionMs = currentTrack.getDurationMs();
                    // If currently playing state, go into stopped automatically after seek end
                    if (state == State.PLAYING) {
                        stop();
                    }
                }
            }
            return positionMs;
        }

        public boolean next() {
            MediaTrack nextTrack = (currentIndex + 1 < playlist.size()) ? playlist.get(currentIndex + 1) : null;
            if (nextTrack != null) {
                currentIndex++;
                // When going next in playing state auto-reset positionMs=0 and play the next song straightaway. When in other states remain silent post-navigation
                stop();
                // Position reset before play call, so we won't have a seek call immediately
                // after play call. This way positionMs=0 will start freshly upon play()
                // call in next state transition.
                // No need of special case handling.
                // If we want play call to resume state transition, we should have an internal
                // method like resume()
                // this.play();
            }
            return false;
        }

        public boolean previous() {
            MediaTrack prevTrack = (currentIndex - 1 >= 0) ? playlist.get(currentIndex - 1) : null;
            if (prevTrack != null) {
                currentIndex--;
                stop();
            }
            return false;
        }

        public void tick(long deltaMs) {
            switch (state) {
                case PLAYING:
                    positionMs = Math.max(0,Math.min(positionMs + deltaMs, getDurationMs()));
                    // If we reach to exact duration length
                    if (getDurationMs() <= positionMs) {
                        stop();
                    }
                    break;
                // Case STATE.STOPPED: Intentionally allowed nothing for STOPPED state. If player needs resume state transition, we should have an internal
                // method like resume()
                // Case STATE.PAUSED: Intentionally allowed nothing for PAUSED state. If player needs resume state transition, we should have an internal
                // method like resume()
                default:
                    // No tick progression for STOPPED/PAUSED, stays the state transition in current status
                    break;
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(v, 100)); // Limit between [0..100]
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
            return mute ? 0 : volume;
        }
    }
}