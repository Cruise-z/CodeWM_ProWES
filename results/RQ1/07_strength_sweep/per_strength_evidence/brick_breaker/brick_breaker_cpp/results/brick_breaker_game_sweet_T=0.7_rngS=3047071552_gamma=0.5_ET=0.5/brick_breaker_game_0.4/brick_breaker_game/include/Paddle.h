#ifndef PADDLE_H
#define PADDLE_H

#include <utility>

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
    std::pair<float, float> getPosition() const;
    float getWidth() const;
    float getHeight() const;
    float getSpeed() const;
};

#endif // PADDLE_H