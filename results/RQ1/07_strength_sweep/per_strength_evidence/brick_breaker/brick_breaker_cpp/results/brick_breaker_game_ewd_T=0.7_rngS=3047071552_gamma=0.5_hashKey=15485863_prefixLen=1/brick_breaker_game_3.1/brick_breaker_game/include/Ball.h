#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;
    int radius_;

public:
    // Constructor with default values
    explicit Ball(int x = 0, int y = 0, int dx = 0, int dy = 0, int radius = 10);
    
    // Getters
    int getX() const;
    int getY() const;
    int getDx() const;
    int getDy() const;
    int getRadius() const;
    
    // Setters
    void setPosition(int x, int y);
    void setVelocity(int dx, int dy);
    void setRadius(int radius);
    
    // Movement logic
    void move();
};

#endif // BALL_H