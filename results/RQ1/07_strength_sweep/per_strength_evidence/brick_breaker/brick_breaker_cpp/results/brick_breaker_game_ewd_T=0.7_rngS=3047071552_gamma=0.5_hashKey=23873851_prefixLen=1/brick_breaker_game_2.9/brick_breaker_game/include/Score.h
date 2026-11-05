#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Constructor initializes score to zero
    Score();
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int get_points() const;

private:
    int points_;  // Current score value
};

#endif // SCORE_H