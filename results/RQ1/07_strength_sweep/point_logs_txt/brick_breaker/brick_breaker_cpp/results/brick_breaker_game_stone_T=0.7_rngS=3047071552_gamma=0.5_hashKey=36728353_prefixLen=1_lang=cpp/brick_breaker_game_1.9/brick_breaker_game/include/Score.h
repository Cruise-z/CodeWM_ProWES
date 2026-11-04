#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int initial_points = 0);
    
    // Update the score when a brick is destroyed
    void update(const Brick& brick);
    
    // Get the current score
    int get_points() const;
    
    // Reset score to initial state
    void reset();
};

#endif // SCORE_H