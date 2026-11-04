#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor with default value
    explicit Score(int points = 0);

    // Get current score
    int get_points() const;

    // Update score
    void update(int points);
};

#endif // SCORE_H