#ifndef PADDLE_H
#define PADDLE_H

#include <utility>

class Paddle {
private:
    std::pair<float, float> position;
    float width;
    float height;
    float speed;

public:
    Paddle(float x = 0.0f, float y = 0.0f, float w = 100.0f, float h = 20.0f, float s = 5.0f);
    
    void move(int direction);
    void setPosition(float x, float y);
    std::pair<float, float> getPosition() const;
    float getWidth() const;
    float getHeight() const;
    float getSpeed() const;
};

#endif // PADDLE_H