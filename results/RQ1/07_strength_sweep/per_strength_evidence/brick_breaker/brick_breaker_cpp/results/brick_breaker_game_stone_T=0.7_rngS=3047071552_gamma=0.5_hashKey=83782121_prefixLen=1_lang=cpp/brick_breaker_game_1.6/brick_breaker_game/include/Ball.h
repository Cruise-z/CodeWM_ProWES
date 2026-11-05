#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    Ball(int x = 0, int y = 0, int dx = 2, int dy = -2);
    
    void move();
    int get_x() const;
    int get_y() const;
    int get_dx() const;
    int get_dy() const;
    void set_dx(int dx);
    void set_dy(int dy);
};

#endif // BALL_H