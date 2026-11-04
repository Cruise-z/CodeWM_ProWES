#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    Ball(int x = 0, int y = 0, int dx = 5, int dy = 5);
    
    void move();
    void setPosition(int x, int y);
    void setVelocity(int dx, int dy);
    
    int getX() const;
    int getY() const;
    int getDX() const;
    int getDY() const;
};

#endif // BALL_H