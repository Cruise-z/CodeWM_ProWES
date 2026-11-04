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
    Paddle(float x = 0.0f, float y = 0.0f, float width = 60.0f, float height = 10.0f);
    
    void move();
    void updatePosition(float x, float y);
    void setVelocity(float vx);
    void moveLeft();
    void moveRight();
    
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getVelocityX() const;
    
    void setPosition(float x, float y);
};

#endif // PADDLE_H