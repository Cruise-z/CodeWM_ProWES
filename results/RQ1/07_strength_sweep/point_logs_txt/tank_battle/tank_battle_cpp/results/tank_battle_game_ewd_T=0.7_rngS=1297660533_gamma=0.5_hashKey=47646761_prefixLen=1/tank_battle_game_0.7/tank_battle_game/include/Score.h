#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int current_score;

public:
    // Constructor initializes score to zero
    Score();
    
    // Destructor
    ~Score() = default;
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int get_score() const;
};

#endif // SCORE_H