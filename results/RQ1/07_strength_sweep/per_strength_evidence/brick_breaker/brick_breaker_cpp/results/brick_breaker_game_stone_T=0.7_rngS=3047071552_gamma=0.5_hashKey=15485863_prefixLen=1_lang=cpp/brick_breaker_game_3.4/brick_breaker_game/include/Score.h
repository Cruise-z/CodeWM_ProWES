#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int initial_points = 0);
    
    // Destructor
    ~Score() = default;
    
    // Update score by adding points
    void update(int points);
    
    // Get current score
    int get_points() const;
    
    // Reset score to zero
    void reset();
};

#endif // SCORE_H