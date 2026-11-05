#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Constructor with default value
    explicit Score(int initial_score = 0);
    
    // Destructor
    ~Score() = default;
    
    // Update the score
    void update(int points);
    
    // Get the current score
    int getScore() const;

private:
    int score_;  // Current score value
};

#endif // SCORE_H