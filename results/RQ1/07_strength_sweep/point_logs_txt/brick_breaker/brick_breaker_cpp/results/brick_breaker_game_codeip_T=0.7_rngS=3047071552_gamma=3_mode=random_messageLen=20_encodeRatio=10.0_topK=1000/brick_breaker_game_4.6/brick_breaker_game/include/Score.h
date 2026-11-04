#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    Score();
    ~Score() = default;
    
    // Update score
    void update(int points);
    
    // Get current score
    int getScore() const;
};

#endif // SCORE_H