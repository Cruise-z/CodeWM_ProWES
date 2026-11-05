#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    // Constructor initializes score to zero
    explicit Score(int initial_score = 0);
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int getScore() const;
};

#endif // SCORE_H