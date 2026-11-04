#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int score_;

public:
    explicit Score(int initial_score = 0);
    ~Score() = default;
    
    void update(int points);
    int getScore() const;
};

#endif // SCORE_H