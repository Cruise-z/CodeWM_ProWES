#ifndef BRICK_H
#define BRICK_H

#include <utility>

class Brick {
private:
    std::pair<float, float> position;
    float width;
    float height;
    bool alive;

public:
    Brick(float x = 50.0f, float y = 50.0f, float w = 80.0f, float h = 20.0f);
    
    void destroy();
    bool isAlive() const;
    void setPosition(float x, float y);
    std::pair<float, float> getPosition() const;
    float getWidth() const;
    float getHeight() const;
};

#endif // BRICK_H