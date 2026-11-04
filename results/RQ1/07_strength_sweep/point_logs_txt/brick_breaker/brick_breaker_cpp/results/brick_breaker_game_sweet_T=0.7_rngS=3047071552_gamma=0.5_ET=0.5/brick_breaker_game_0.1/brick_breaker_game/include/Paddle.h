#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    float speed_;

public:
    Paddle();
    ~Paddle() = default;
    
    void moveRight();
    void moveLeft();
    void setPosition(float x, float y);
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    void setSpeed(float speed);
    float getSpeed() const;
};

#endif // PADDLE_H