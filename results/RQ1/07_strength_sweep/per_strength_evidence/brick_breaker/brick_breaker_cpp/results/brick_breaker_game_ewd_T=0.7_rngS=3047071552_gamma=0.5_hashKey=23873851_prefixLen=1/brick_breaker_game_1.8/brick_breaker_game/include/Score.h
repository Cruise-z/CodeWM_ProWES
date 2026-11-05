#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    // Constructor initializes score to zero
    explicit Score(int initial_score = 0);
    
    // Get current score
    int getScore() const;
    
    // Update score by adding points
    void update(int points);
};

#endif // SCORE_H