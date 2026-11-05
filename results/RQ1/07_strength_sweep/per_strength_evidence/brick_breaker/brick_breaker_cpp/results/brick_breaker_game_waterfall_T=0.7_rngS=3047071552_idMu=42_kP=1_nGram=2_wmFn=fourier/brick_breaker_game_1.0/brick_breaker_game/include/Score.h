#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    Score();
    ~Score() = default;
    
    // Get current score
    int getPoints() const;
    
    // Update score
    void update(int points);
};

#endif // SCORE_H