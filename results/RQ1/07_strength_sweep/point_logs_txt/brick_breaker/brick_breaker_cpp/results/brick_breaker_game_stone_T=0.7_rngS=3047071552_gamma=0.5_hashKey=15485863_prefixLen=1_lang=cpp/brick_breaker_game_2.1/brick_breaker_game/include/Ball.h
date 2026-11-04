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
    explicit Ball(float x = 0.0f, float y = 0.0f, float dx = 0.0f, float dy = 0.0f, float radius = 5.0f);

    // Move the ball based on its velocity
    void move();

    // Getters
    float getX() const;
    float getY() const;
    float getRadius() const;

    // Setters
    void setX(float x);
    void setY(float y);
    void setDx(float dx);
    void setDy(float dy);
    void setVelocity(float dx, float dy);
};

#endif // BALL_H