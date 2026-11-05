#ifndef BRICK_H
#define BRICK_H

#include <utility>

class Brick {
private:
    std::pair<float, float> position;
    float width;
    float height;
    bool destroyed;

public:
    Brick(float x = 0.0f, float y = 0.0f, float w = 50.0f, float h = 20.0f);
    
    void destroy();
    void setPosition(float x, float y);
    std::pair<float, float> getPosition() const;
    float getWidth() const;
    float getHeight() const;
    bool isDestroyed() const;
};

#endif // BRICK_H