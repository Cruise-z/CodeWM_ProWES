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
    
    void moveUp();
    void moveDown();
    void setPosition(float x, float y);
    void setVelocity(float v);
    
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getVelocity() const;
};

#endif // PADDLE_H