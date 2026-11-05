#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Constructor initializes score to zero
    Score();
    
    // Update the score based on game events
    void update();
    
    // Get the current score
    int getScore() const;

private:
    int score_;  // Current score value
};

#endif // SCORE_H