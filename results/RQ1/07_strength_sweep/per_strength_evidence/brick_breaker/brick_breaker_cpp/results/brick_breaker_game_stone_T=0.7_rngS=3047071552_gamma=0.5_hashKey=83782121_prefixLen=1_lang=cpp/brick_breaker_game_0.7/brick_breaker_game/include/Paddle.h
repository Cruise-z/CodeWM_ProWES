#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float velocity_;

public:
    Paddle(float x = 0.0f, float y = 0.0f, float width = 100.0f, float height = 20.0f);
    
    void moveLeft();
    void moveRight();
    void updatePosition(float x, float y);
    
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getVelocity() const;
    
    void setPosition(float x, float y);
    void setVelocity(float velocity);
};

#endif // PADDLE_H