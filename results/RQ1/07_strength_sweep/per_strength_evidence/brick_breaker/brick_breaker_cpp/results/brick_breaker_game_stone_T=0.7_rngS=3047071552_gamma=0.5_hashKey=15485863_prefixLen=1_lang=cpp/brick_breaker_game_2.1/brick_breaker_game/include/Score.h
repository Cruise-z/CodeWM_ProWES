#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int points = 0);

    // Update the score when a brick is destroyed
    void update(const int points_to_add);

    // Get current score
    int getPoints() const;

    // Reset score to zero
    void reset();
};

#endif // SCORE_H