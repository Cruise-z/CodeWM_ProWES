#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Constructor initializes score to zero
    Score();
    
    // Destructor
    ~Score() = default;
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int getPoints() const;

private:
    int points_;  // Current score
};

#endif // SCORE_H