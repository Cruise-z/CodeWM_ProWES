#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Default constructor initializes score to 0
    Score() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Score(const Score&) = delete;
    Score& operator=(const Score&) = delete;
    
    // Move constructor and assignment operator
    Score(Score&& other) noexcept = default;
    Score& operator=(Score&& other) noexcept = default;
    
    // Destructor
    ~Score() = default;
    
    // Update the score when a tank is destroyed
    void update();
    
    // Get the current score
    int get_score() const;

private:
    int score_ = 0;
};

#endif // SCORE_H