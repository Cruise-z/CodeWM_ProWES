#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int value_;

public:
    Score();
    void update();
    int get_value() const;
};

#endif // SCORE_H