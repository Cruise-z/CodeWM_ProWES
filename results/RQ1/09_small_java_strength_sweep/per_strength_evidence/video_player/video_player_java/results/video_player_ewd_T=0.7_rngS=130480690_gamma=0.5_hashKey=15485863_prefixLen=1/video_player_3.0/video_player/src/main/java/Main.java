import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create a playlist
        Playlist playlist = new Playlist();
        
        // Add media tracks
        MediaTrack track1 = new MediaTrack("t1", "Demo Track 1", 1000);
        MediaTrack track2 = new MediaTrack("t2", "Demo Track 2", 2000);
        playlist.add(track1);
        playlist.add(track2);
        
        // Create a player
        Player player = new Player(playlist);
        
        // Play, tick, stop
        player.play();
        player.tick(500);
        player.stop();
        
        // Additional operations can be added here for demonstration purposes
        player.setVolume(50);
        player.mute();
        player.unmute();
        
        player.seek(1500);
        player.next();
        player.previous();
        
        player.reset();
        
        player.advanceTime(1000);
    }

    public static class MediaTrack {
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

    public static class Playlist {
        private final List<MediaTrack> tracks;

        public Playlist() {
            this.tracks = new ArrayList<>();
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

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    public static class DeterministicClock {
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
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;
        private DeterministicClock clock;

        public Player(Playlist playlist) {
            this.playlist = playlist;
            this.currentIndex = 0;
            this.state = State.STOPPED;
            this.positionMs = 0L;
            this.volume = 50;  // Default volume level
            this.muted = false;
            this.clock = new DeterministicClock();
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (currentIndex >= 0 && currentIndex < playlist.size()) {
                if (state == State.PAUSED) {
                    state = State.PLAYING;
                } else if (state == State.STOPPED) {
                    state = State.PLAYING;
                    positionMs = 0L;
                }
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
            targetMs = Math.max(0L, Math.min(duration, targetMs));
            positionMs = targetMs;
            return positionMs;
        }

        public boolean next() {
            if (currentIndex < playlist.size() - 1) {
                currentIndex++;
                positionMs = 0L;
                if (state != State.STOPPED) {
                    state = State.PLAYING;
                }
                return true;
            } else {
                stop();
                return false;
            }
        }

        public boolean previous() {
            if (currentIndex > 0) {
                currentIndex--;
                positionMs = 0L;
                if (state != State.STOPPED) {
                    state = State.PLAYING;
                }
                return true;
            } else {
                stop();
                return false;
            }
        }

        public void tick(long deltaMs) {
            if (state == State.PLAYING) {
                positionMs += deltaMs;
                long duration = getDurationMs();
                if (positionMs >= duration) {
                    positionMs = duration;
                    if (!next()) {
                        stop();
                    }
                }
                clock.advance(deltaMs);
            }
        }

        public void setVolume(int v) {
            volume = Math.max(0, Math.min(100, v));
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

        public void reset() {
            stop();
            currentIndex = 0;
        }

        public void advanceTime(long deltaMs) {
            tick(deltaMs);
        }
    }

    public enum State {
        STOPPED,
        PLAYING,
        PAUSED
    }
}