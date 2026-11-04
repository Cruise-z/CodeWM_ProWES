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
    float getDX() const;
    float getDY() const;

    // Setters for ball properties
    void setX(float x);
    void setY(float y);
    void setDX(float dx);
    void setDY(float dy);
    void setRadius(float radius);
};

#endif // BALL_H