#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int current_score;

public:
    Score();
    ~Score() = default;
    
    void update(int points);
    int get_score() const;
};

#endif // SCORE_H