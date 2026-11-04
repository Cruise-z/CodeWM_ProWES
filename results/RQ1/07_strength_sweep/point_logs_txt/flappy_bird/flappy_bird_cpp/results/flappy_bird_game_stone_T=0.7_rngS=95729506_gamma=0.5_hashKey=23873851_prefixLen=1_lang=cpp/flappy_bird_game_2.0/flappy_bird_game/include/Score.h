#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    Score();
    void update();
    int GetScore() const;
};

#endif // SCORE_H