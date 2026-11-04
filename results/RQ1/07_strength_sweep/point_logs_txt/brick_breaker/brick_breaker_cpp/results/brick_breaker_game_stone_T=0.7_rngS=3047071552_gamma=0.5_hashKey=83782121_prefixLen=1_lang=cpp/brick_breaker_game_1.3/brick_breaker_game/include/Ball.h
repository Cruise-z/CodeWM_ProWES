#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    Ball(int x, int y, int dx, int dy);
    ~Ball() = default;
    
    void move();
    int get_x() const;
    int get_y() const;
};

#endif // BALL_H