#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    Score();
    ~Score() = default;
    
    void update(int points);
    int get_score() const;

private:
    int score_;
};

#endif // SCORE_H