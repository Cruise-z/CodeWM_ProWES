#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    // Default constructor initializes score to 0
    Score();
    
    // Destructor
    ~Score() = default;
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int get_score() const;
};

#endif // SCORE_H