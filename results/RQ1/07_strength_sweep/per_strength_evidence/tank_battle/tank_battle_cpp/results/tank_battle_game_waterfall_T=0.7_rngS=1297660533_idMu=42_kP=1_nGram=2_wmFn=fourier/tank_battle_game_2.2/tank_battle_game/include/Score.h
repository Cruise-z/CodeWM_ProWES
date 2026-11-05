#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score();

    // Update the score by adding points
    void update(int points);

    // Get the current score
    int get_points() const;
};

#endif // SCORE_H