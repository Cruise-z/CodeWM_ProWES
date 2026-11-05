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
    // Constructor with default values
    explicit Ball(float x = 0.0f, float y = 0.0f, float radius = 5.0f);
    
    // Destructor
    ~Ball() = default;
    
    // Getters
    float getX() const;
    float getY() const;
    float getRadius() const;
    float getVelocityX() const;
    float getVelocityY() const;
    
    // Setters
    void setPosition(float x, float y);
    void setVelocity(float vx, float vy);
    void setRadius(float radius);
    
    // Movement logic
    void move();
};

#endif // BALL_H