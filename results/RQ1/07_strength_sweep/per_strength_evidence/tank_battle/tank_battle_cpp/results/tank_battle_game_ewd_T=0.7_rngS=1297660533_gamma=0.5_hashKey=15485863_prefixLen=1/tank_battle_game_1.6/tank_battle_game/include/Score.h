#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score;

public:
    // Constructor initializes score to zero
    Score();
    
    // Update score when a tank is destroyed
    void update();
    
    // Get current score
    int get_score() const;
};

#endif // SCORE_H