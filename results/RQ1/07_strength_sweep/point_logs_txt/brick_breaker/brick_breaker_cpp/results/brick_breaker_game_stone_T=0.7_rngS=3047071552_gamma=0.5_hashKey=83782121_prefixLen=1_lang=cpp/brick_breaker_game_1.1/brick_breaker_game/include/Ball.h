#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float velocity_x_;
    float velocity_y_;
    float radius_;

public:
    Ball(float x = 0.0f, float y = 0.0f, float radius = 10.0f);
    
    void move();
    void updatePosition();
    
    // Getters
    float getX() const;
    float getY() const;
    float getRadius() const;
    
    // Setters
    void setPosition(float x, float y);
    void setVelocity(float vx, float vy);
    void setRadius(float radius);
    
    // Collision helpers
    bool collidesWith(const Ball& other) const;
    bool collidesWithPaddle(float paddle_x, float paddle_y, float paddle_width, float paddle_height) const;
    bool collidesWithBrick(float brick_x, float brick_y, float brick_width, float brick_height) const;
};

#endif // BALL_H