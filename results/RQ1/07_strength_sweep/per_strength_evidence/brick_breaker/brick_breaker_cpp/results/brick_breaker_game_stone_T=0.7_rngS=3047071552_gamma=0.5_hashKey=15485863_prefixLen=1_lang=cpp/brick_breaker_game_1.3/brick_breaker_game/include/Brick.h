#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool destroyed_;

public:
    Brick(float x = 0.0f, float y = 0.0f, float width = 50.0f, float height = 20.0f);
    
    void destroy();
    bool is_destroyed() const;
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
    
    // Setters
    void set_x(float x);
    void set_y(float y);
    void set_width(float width);
    void set_height(float height);
    
    // Utility methods
    void reset(float x, float y, float width, float height);
};

#endif // BRICK_H