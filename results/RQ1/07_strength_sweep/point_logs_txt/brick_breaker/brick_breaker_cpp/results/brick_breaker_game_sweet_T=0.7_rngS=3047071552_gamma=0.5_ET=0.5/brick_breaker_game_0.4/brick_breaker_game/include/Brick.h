#ifndef BRICK_H
#define BRICK_H

#include <utility>

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool destroyed_;

public:
    Brick();
    ~Brick() = default;
    
    void setPosition(float x, float y);
    void setDimensions(float width, float height);
    void setDestroyed(bool destroyed);
    
    std::pair<float, float> getPosition() const;
    float getWidth() const;
    float getHeight() const;
    bool isDestroyed() const;
};

#endif // BRICK_H