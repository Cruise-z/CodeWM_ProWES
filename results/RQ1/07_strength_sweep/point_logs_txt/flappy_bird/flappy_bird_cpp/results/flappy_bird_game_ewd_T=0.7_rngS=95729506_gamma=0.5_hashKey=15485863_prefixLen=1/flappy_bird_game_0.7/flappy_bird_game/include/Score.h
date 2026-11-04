#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    Score();
    ~Score();
    
    void update();
    
    // Get current score (for testing purposes)
    int getScore() const;

private:
    int score_;
};

#endif // SCORE_H