#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int initial_points = 0);
    
    // Get current score
    int getPoints() const;
    
    // Update score when brick is destroyed
    void update(const int points_to_add);
    
    // Reset score to zero
    void reset();
};

#endif // SCORE_H