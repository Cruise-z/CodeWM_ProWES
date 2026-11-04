#ifndef BRICK_H
#define BRICK_H

#include <cstdint>

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool destroyed_;

public:
    explicit Brick(float x = 0.0f, float y = 0.0f, float width = 75.0f, float height = 20.0f);
    
    void destroy();
    bool is_destroyed() const;
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
};

#endif // BRICK_H