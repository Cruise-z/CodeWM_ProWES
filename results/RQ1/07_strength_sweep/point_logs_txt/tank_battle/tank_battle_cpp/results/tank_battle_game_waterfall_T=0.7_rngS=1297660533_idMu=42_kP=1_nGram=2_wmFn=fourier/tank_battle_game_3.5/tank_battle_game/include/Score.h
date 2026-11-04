#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    // Constructor initializes score to zero
    explicit Score(int initial_score = 0);
    
    // Update the score when a tank is destroyed
    void update();
    
    // Get the current score
    int get_score() const;
};

#endif // SCORE_H