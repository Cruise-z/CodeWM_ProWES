#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int points = 0);

    // Update the score by adding the specified points
    void update(int points);

    // Get the current score
    int getPoints() const;
};

#endif // SCORE_H