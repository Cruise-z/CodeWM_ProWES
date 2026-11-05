#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Default constructor initializes score to zero
    Score();

    // Destructor
    ~Score() = default;

    // Update the score by adding points
    void update(int points);

    // Get the current score
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H