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
    explicit Ball(int x = 0, int y = 0, int dx = 5, int dy = 5, int radius = 10);
    
    // Move the ball based on its velocity
    void move();
    
    // Getters
    int getX() const;
    int getY() const;
    int getRadius() const;
    
    // Setters
    void setX(int x);
    void setY(int y);
    void setDx(int dx);
    void setDy(int dy);
    void setRadius(int radius);
    
    // Reset ball to center with given velocity
    void reset(int dx = 5, int dy = 5);
};

#endif // BALL_H