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
    int getDX() const;
    int getDY() const;
    
    void setX(int x);
    void setY(int y);
    void setDX(int dx);
    void setDY(int dy);
};

#endif // BALL_H