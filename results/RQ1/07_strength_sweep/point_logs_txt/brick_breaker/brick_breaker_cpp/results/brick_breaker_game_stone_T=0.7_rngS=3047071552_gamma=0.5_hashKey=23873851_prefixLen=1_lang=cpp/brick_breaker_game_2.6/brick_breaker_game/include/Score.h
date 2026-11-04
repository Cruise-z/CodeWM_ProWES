#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    // Constructor initializes score to zero
    explicit Score(int points = 0);
    
    // Get current points
    int getPoints() const;
    
    // Update score by adding points
    void update(int points);
};

#endif // SCORE_H