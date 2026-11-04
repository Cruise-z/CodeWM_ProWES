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
    
    int getX() const;
    int getY() const;
    
    int getDx() const;
    int getDy() const;
    
    void setX(int x);
    void setY(int y);
    void setDx(int dx);
    void setDy(int dy);
};

#endif // BALL_H