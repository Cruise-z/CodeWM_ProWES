#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points;

public:
    Score(int initialPoints = 0);
    
    void update(int pointsToAdd);
    int getPoints() const;
};

#endif // SCORE_H