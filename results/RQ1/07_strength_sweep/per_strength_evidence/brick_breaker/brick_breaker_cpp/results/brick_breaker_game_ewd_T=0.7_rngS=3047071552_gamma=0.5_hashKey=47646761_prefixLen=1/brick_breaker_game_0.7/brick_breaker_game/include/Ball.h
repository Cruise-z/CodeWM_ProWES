#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    Ball(int x = 0, int y = 0, int dx = 0, int dy = 0);
    
    void move();
    
    // Getters
    int getX() const;
    int getY() const;
    int getDx() const;
    int getDy() const;
    
    // Setters
    void setX(int x);
    void setY(int y);
    void setDx(int dx);
    void setDy(int dy);
};

#endif // BALL_H