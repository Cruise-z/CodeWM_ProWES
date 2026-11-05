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
    // Constructor with default values
    explicit Brick(float x = 0.0f, float y = 0.0f, float width = 75.0f, float height = 20.0f);
    
    // Destructor
    ~Brick() = default;
    
    // Check if the brick is destroyed
    bool is_destroyed() const;
    
    // Destroy the brick
    void destroy();
    
    // Getters
    float get_x() const;
    float get_y() const;
    float get_width() const;
    float get_height() const;
    
    // Setters
    void set_position(float x, float y);
    
    // Reset brick to initial state
    void reset();
};

#endif // BRICK_H