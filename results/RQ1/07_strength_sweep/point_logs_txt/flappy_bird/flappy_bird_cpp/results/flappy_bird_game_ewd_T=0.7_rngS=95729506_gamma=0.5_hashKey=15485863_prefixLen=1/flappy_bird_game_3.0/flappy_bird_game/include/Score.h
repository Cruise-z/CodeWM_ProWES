#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    Score();
    ~Score();
    
    void update();
    int GetValue() const;
    
private:
    int score_;
};

#endif // SCORE_H