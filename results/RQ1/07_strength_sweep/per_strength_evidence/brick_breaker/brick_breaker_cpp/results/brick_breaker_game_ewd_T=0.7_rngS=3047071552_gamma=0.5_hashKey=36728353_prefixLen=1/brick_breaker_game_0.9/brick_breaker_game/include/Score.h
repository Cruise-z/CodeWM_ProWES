#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    Score();
    ~Score() = default;
    
    void update(int points);
    int getPoints() const;
};

#endif // SCORE_H