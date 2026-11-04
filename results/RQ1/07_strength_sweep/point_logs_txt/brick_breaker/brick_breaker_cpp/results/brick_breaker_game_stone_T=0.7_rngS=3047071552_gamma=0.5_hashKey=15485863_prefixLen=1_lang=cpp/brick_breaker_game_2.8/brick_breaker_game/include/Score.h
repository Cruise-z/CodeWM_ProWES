#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor with default value
    explicit Score(int points = 0);
    
    // Destructor
    ~Score() = default;
    
    // Update the score
    void update(int points);
    
    // Get current score
    int get_points() const;
    
    // Reset score to zero
    void reset();
};

#endif // SCORE_H