#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    Ball();
    ~Ball() = default;
    
    void move();
    void setPosition(int x, int y);
    void setDirection(int dx, int dy);
    
    int getPositionX() const;
    int getPositionY() const;
    int getDirectionX() const;
    int getDirectionY() const;
};

#endif // BALL_H