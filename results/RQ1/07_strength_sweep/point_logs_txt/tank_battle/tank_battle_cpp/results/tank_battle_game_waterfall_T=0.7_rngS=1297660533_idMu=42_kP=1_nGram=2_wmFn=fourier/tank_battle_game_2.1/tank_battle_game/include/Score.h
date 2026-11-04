#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Constructor initializes score to zero
    Score();
    
    // Disable copy constructor and assignment operator
    Score(const Score&) = delete;
    Score& operator=(const Score&) = delete;
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H