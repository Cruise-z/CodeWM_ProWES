#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor with default value
    explicit Score(int points = 0);

    // Get current points
    int getPoints() const;

    // Update score by adding points
    void update(int points);

    // Reset score to zero
    void reset();
};

#endif // SCORE_H