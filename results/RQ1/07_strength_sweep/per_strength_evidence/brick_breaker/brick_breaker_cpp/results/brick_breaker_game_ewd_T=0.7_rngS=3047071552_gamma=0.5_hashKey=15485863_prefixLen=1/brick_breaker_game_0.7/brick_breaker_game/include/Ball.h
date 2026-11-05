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
    
    void move();
    void setPosition(int x, int y);
    int getX() const;
    int getY() const;
    int getDx() const;
    int getDy() const;
};

#endif // BALL_H