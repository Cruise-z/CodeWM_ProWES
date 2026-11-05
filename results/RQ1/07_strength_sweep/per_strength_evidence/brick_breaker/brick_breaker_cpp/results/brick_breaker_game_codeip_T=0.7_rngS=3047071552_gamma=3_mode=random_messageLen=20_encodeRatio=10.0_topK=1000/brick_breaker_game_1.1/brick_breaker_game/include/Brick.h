#ifndef BRICK_H
#define BRICK_H

#include <utility>

class Brick {
private:
    std::pair<int, int> position_;
    int width_;
    int height_;
    bool destroyed_;

public:
    Brick();
    ~Brick() = default;
    
    void setPosition(int x, int y);
    void setDimensions(int width, int height);
    void destroy();
    
    std::pair<int, int> getPosition() const;
    int getWidth() const;
    int getHeight() const;
    bool isDestroyed() const;
};

#endif // BRICK_H