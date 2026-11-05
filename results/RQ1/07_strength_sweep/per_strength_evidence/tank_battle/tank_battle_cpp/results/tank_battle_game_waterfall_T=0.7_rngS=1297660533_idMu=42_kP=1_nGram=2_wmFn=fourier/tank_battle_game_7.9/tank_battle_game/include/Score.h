#ifndef SCORE_H
#define SCORE_H

class Score {
public:
    Score();
    ~Score();
    
    int get_score() const;
    void update(int points);

private:
    int score_;
};

#endif // SCORE_H