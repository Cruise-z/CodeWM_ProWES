#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Constructor initializes score to zero
    Score();
    
    // Disable copy constructor and assignment operator
    Score(const Score&) = delete;
    Score& operator=(const Score&) = delete;
    
    // Update score by adding points
    void update(int points);
    
    // Get current score
    int get_points() const;

private:
    int points_;
};

#endif // SCORE_H