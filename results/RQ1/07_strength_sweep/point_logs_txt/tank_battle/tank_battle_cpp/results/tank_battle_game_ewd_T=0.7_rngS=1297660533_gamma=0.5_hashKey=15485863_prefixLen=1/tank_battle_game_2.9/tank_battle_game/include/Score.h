#ifndef SCORE_H
#define SCORE_H

class Score {
private:
    int points;

public:
    Score();
    ~Score();
    
    void update();
    int get_points() const;
};

#endif // SCORE_H