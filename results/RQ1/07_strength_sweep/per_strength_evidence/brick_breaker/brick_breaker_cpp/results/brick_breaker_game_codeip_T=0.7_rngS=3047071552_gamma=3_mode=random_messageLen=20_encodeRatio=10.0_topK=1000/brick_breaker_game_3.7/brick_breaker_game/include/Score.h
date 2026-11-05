#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    Score(int initial_score = 0);
    
    void update(int points);
    int getScore() const;
};

#endif // SCORE_H