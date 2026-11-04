#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int points = 0);
    
    // Get current score
    int points() const;
    
    // Update score by adding points
    void update(int points);
    
    // Reset score to zero
    void reset();
};

#endif // SCORE_H