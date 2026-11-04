#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;

public:
    // Constructor with default values
    explicit Ball(int x = 0, int y = 0, int dx = 2, int dy = 2);
    
    // Getters
    int getX() const;
    int getY() const;
    int getDX() const;
    int getDY() const;
    
    // Setters
    void setX(int x);
    void setY(int y);
    void setDX(int dx);
    void setDY(int dy);
    
    // Position setter
    void setPosition(int x, int y);
    
    // Move the ball
    void move();
};

#endif // BALL_H