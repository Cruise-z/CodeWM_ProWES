#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float velocity_x_;
    float max_velocity_x_;

public:
    Paddle(float x = 0.0f, float y = 0.0f, float width = 100.0f, float height = 20.0f);
    
    void move();
    void updatePosition();
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    
    // Setters
    void setPosition(float x, float y);
    void setVelocity(float vx);
    void setMaxVelocity(float max_vx);
    
    // Movement controls
    void moveLeft();
    void moveRight();
    void stop();
};

#endif // PADDLE_H