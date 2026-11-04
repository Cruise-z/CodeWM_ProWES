#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int current_score;

public:
    Score();
    ~Score() = default;
    
    void update();
    int getScore() const;
};

#endif // SCORE_H