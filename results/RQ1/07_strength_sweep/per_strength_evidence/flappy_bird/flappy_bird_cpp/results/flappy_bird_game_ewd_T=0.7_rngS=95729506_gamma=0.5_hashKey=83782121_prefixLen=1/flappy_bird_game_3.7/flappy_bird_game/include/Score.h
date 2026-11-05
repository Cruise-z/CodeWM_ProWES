#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    Score();
    ~Score();
    
    void update();
    int getValue() const;
    
private:
    int value_;
};

#endif // SCORE_H