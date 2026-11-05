#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int value_;

public:
    Score();
    ~Score() = default;
    
    void update();
    int getValue() const;
};

#endif // SCORE_H