#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Default constructor initializes score to 0
    Score();

    // Update the score by adding points
    void update(int points);

    // Get the current score
    int get_points() const;

private:
    int points_;
};

#endif // SCORE_H