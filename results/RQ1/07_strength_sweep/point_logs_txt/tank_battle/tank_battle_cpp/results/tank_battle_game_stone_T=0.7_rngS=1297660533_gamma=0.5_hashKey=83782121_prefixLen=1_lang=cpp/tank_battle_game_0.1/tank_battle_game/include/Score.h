#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score;

public:
    // Constructor initializes score to 0
    Score();
    
    // Default destructor
    ~Score() = default;
    
    // Update the score by adding the given points
    void update(int points);
    
    // Get the current score
    int get_score() const;
};

#endif // SCORE_H