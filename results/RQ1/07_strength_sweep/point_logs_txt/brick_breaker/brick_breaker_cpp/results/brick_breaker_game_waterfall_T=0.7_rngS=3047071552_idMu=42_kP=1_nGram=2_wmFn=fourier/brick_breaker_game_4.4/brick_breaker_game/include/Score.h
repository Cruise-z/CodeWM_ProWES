#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points;

public:
    Score();
    ~Score() = default;
    
    void update(int pointsEarned);
    int getPoints() const;
};

#endif // SCORE_H