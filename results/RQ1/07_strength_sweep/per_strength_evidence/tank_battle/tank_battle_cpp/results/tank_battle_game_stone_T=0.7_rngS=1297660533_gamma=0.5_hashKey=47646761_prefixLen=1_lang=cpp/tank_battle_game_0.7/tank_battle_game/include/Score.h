#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int current_score;

public:
    // Constructor initializes score to zero
    Score();
    
    // Delete copy constructor and assignment operator to prevent copying
    Score(const Score&) = delete;
    Score& operator=(const Score&) = delete;
    
    // Move constructor and assignment operator
    Score(Score&& other) noexcept;
    Score& operator=(Score&& other) noexcept;
    
    // Destructor
    ~Score() = default;
    
    // Get current score
    int get_score() const;
    
    // Update score by adding points
    void update(int points);
};

#endif // SCORE_H