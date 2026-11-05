#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int currentScore;

public:
    Score();
    void update();
    int getScore() const;
};

#endif // SCORE_H