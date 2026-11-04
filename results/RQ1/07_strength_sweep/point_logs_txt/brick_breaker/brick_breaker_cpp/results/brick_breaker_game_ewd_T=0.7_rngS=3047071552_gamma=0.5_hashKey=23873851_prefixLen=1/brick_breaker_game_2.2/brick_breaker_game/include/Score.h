#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    Score() = default;
    virtual ~Score() = default;
    
    // Update the score based on game events
    virtual void update(int points);
    
    // Get the current score
    virtual int getScore() const;

private:
    int score_ = 0;  // Current score
};

#endif // SCORE_H