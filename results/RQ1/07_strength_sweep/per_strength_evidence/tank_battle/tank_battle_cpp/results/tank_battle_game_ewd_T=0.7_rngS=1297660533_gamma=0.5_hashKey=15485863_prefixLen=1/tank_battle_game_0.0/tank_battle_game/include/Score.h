#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Default constructor
    Score();
    
    // Delete copy constructor and assignment operator to prevent copying
    Score(const Score&) = delete;
    Score& operator=(const Score&) = delete;
    
    // Move constructor and assignment operator
    Score(Score&& other) noexcept;
    Score& operator=(Score&& other) noexcept;
    
    // Destructor
    ~Score() = default;
    
    // Update the score when a tank is destroyed
    void update();
    
    // Get the current score
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H