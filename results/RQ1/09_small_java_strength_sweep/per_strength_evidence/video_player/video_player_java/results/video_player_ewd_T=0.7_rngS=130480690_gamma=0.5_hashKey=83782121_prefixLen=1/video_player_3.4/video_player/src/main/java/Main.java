import java.util.ArrayList;
import java.util.List;

class Main {

    public static class MediaTrack {
        public final String id;
        public final String title;
        public final long durationMs;

        public MediaTrack(String id, String title, long durationMs) {
            if (durationMs < 0) {
                throw new IllegalArgumentException("Duration must be non-negative");
            }
            this.id = id;
            this.title = title;
            this.durationMs = durationMs;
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
            if (idx < 0 || idx >= tracks.size()) {
                throw new IndexOutOfBoundsException("Index " + idx + " is out of bounds for playlist size " + tracks.size());
            }
            return tracks.get(idx);
        }

        public List<MediaTrack> all() {
            return new ArrayList<>(tracks);
        }
    }

    public static class DeterministicClock {
        private long nowMs;

        public DeterministicClock() {
            this.nowMs = 0;
        }

        public long now() {
            return nowMs;
        }

        public void reset() {
            nowMs = 0;
        }

        public long advance(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Advance delta must be non-negative");
            }
            nowMs += deltaMs;
            return nowMs;
        }
    }

    public static enum State {
        STOPPED, PLAYING, PAUSED
    }

    public static class Player {
        private final Playlist playlist;
        private int currentIndex;
        private State state;
        private long positionMs;
        private int volume;
        private boolean muted;

        public Player(Playlist playlist) {
            if (playlist == null) {
                throw new IllegalArgumentException("Playlist cannot be null");
            }
            this.playlist = playlist;
            this.currentIndex = -1;
            this.state = State.STOPPED;
            this.positionMs = 0;
            this.volume = 50;
            this.muted = false;
        }

        public State getState() {
            return state;
        }

        public void play() {
            if (playlist.size() > 0 && state != State.PLAYING) {
                if (currentIndex == -1) {
                    currentIndex = 0;
                }
                this.state = State.PLAYING;
            }
        }

        public void pause() {
            if (state == State.PLAYING) {
                this.state = State.PAUSED;
            }
        }

        public void stop() {
            if (state != State.STOPPED) {
                this.currentIndex = -1;
                this.positionMs = 0;
                this.state = State.STOPPED;
            }
        }

        public long getPositionMs() {
            return positionMs;
        }

        public long getDurationMs() {
            if (currentIndex != -1) {
                return playlist.get(currentIndex).durationMs;
            } else {
                return 0;
            }
        }

        public MediaTrack getCurrentTrack() {
            if (currentIndex != -1) {
                return playlist.get(currentIndex);
            } else {
                return null;
            }
        }

        public int getCurrentIndex() {
            return currentIndex;
        }

        public long seek(long targetMs) {
            if (currentIndex != -1) {
                if (targetMs < 0) {
                    positionMs = 0;
                } else if (targetMs > getDurationMs()) {
                    stop();
                } else {
                    positionMs = targetMs;
                }
            } else {
                stop();
            }
            return positionMs;
        }

        public boolean next() {
            if (currentIndex != -1 && currentIndex + 1 < playlist.size()) {
                currentIndex++;
                positionMs = 0;
                return true;
            } else {
                stop();
                return false;
            }
        }

        public boolean previous() {
            if (currentIndex != -1 && currentIndex - 1 >= 0) {
                currentIndex--;
                positionMs = 0;
                return true;
            } else {
                stop();
                return false;
            }
        }

        public void tick(long deltaMs) {
            if (deltaMs < 0) {
                throw new IllegalArgumentException("Tick delta must be non-negative");
            }
            if (state == State.PLAYING) {
                if (currentIndex != -1) {
                    long durationMs = getDurationMs();
                    if (positionMs + deltaMs <= durationMs) {
                        positionMs += deltaMs;
                    } else {
                        stop();
                    }
                }
            }
        }

        public void setVolume(int v) {
            if (v < 0) {
                this.volume = 0;
            } else if (v > 100) {
                this.volume = 100;
            } else {
                this.volume = v;
            }
        }

        public int getVolume() {
            return volume;
        }

        public void mute() {
            this.muted = true;
        }

        public void unmute() {
            this.muted = false;
        }

        public boolean isMuted() {
            return muted;
        }

        public int getEffectiveVolume() {
            return muted ? 0 : volume;
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        MediaTrack track1 = new MediaTrack("1", "Track 1", 10000);
        MediaTrack track2 = new MediaTrack("2", "Track 2", 12000);

        playlist.add(track1);
        playlist.add(track2);

        Player player = new Player(playlist);
        player.play();
        player.tick(5000);

        assert player.getPositionMs() == 5000;
        assert player.getCurrentTrack().title.equals("Track 1");

        player.next();
        assert player.getCurrentTrack().title.equals("Track 2");

        player.seek(11900);
        assert player.getPositionMs() == 11900;

        player.pause();
        assert player.getState() == State.PAUSED;

        player.stop();
        assert player.getState() == State.STOPPED;

        System.out.println("Main.demo: All assertions passed.");
    }
}