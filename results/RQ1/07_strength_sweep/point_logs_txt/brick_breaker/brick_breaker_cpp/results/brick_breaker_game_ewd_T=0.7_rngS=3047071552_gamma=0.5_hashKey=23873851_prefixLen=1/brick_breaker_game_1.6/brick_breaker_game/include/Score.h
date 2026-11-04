#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    // Constructor with default value
    explicit Score(int initial_score = 0);
    
    // Destructor
    ~Score() = default;
    
    // Get current score
    int getScore() const;
    
    // Update score by adding points
    void update(int points);
};

#endif // SCORE_H