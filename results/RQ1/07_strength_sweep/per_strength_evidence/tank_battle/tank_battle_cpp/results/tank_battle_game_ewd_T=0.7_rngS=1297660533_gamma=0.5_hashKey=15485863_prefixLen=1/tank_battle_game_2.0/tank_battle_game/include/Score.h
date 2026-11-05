#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    // Default constructor initializes score to 0
    Score();
    
    // Update the score when a tank is destroyed
    void update();
    
    // Get the current score
    int get_score() const;
};

#endif // SCORE_H