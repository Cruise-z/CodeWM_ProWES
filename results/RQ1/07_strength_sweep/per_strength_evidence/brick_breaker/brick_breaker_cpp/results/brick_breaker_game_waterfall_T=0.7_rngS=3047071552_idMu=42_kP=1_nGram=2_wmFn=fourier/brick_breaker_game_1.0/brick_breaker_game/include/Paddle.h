#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float velocity_x_;

public:
    Paddle();
    ~Paddle() = default;
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    
    // Setters
    void setPosition(float x, float y);
    void setSize(float width, float height);
    void setVelocityX(float vx);
    
    // Movement
    void move();
};

#endif // PADDLE_H