#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    Score();
    ~Score() = default;
    
    void update(int points);
    int getScore() const;
};

#endif // SCORE_H