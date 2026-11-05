#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    // Constructor initializes score to zero
    Score();
    
    // Update the score by adding points
    void update(int points);
    
    // Get the current score
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H