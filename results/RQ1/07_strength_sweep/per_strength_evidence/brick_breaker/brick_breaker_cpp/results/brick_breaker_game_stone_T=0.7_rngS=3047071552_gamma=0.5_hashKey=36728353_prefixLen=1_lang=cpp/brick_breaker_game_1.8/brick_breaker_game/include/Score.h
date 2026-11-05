#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int points = 0);
    
    // Update score when a brick is destroyed
    void update();
    
    // Get current score
    int get_points() const;
    
    // Reset score to zero
    void reset();
};

#endif // SCORE_H