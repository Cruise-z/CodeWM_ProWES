#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    bool destroyed_;

public:
    // Constructor with default values
    explicit Brick(double x = 0.0, double y = 0.0, double width = 20.0, double height = 10.0);
    
    // Check if the brick is destroyed
    bool is_destroyed() const;
    
    // Destroy the brick
    void destroy();
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_width() const;
    double get_height() const;
    
    // Setters
    void set_position(double x, double y);
    void set_size(double width, double height);
    
    // Reset brick to initial state
    void reset();
};

#endif // BRICK_H