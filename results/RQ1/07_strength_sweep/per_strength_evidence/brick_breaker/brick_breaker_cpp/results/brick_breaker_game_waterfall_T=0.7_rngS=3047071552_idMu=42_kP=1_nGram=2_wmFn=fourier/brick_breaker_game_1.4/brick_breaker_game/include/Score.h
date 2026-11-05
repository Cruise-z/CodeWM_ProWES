#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points_;

public:
    Score();
    
    void update(int points);
    int getPoints() const;
};

#endif // SCORE_H