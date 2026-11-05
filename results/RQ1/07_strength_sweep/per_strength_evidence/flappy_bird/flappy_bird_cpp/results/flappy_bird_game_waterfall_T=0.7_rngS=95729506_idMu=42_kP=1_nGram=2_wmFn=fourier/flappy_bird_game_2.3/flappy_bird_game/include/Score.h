#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int value_;

public:
    Score(int initial_value = 0);
    
    void update();
    int getValue() const;
};

#endif // SCORE_H