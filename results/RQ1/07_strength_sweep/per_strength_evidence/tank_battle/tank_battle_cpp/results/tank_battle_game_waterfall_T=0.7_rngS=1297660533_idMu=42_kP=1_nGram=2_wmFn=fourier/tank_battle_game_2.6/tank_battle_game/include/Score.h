#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    // Constructor initializes score to zero
    explicit Score();
    
    // Copy constructor
    Score(const Score& other);
    
    // Assignment operator
    Score& operator=(const Score& other);
    
    // Move constructor
    Score(Score&& other) noexcept;
    
    // Move assignment operator
    Score& operator=(Score&& other) noexcept;
    
    // Destructor
    ~Score() = default;
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int get_score() const;
};

#endif // SCORE_H