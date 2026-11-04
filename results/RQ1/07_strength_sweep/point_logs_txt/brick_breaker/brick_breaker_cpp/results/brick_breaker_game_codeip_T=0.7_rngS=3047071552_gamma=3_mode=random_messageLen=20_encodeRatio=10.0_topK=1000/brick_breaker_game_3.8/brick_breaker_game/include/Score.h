#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points;

public:
    Score(int initialPoints = 0);
    
    void update(int pointsEarned);
    int getScore() const;
};

#endif // SCORE_H