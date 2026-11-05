#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float dx_;
    float dy_;
    float radius_;

public:
    // Constructor with default values
    explicit Ball(float x = 400.0f, float y = 300.0f, float dx = 5.0f, float dy = -5.0f, float radius = 10.0f);
    
    // Move the ball based on its velocity
    void move();
    
    // Getters for ball properties
    float getX() const;
    float getY() const;
    float getRadius() const;
    float getDx() const;
    float getDy() const;
    
    // Setters for ball properties
    void setX(float x);
    void setY(float y);
    void setDx(float dx);
    void setDy(float dy);
    void setRadius(float radius);
    
    // Reverse the ball's horizontal or vertical direction
    void reverseX();
    void reverseY();
};

#endif // BALL_H