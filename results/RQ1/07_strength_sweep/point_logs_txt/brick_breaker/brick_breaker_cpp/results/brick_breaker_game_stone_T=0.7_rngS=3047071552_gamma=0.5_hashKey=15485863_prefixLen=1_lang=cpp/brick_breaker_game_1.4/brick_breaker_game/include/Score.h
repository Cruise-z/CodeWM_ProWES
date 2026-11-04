#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor with default value
    explicit Score(int points = 0);

    // Delete copy constructor and assignment operator to prevent copying
    Score(const Score&) = delete;
    Score& operator=(const Score&) = delete;

    // Get current score
    int get_points() const;

    // Update score by adding points
    void update(int points);

    // Reset score to zero
    void reset();
};

#endif // SCORE_H