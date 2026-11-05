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
    
    void moveLeft();
    void moveRight();
    void setPosition(float x, float y);
    void setSize(float width, float height);
    void setSpeed(float speed);
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    float getSpeed() const;
};

#endif // PADDLE_H