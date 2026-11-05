#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    int x_;
    int y_;
    int width_;
    int height_;
    bool destroyed_;

public:
    // Constructor with default values
    explicit Brick(int x = 0, int y = 0, int width = 50, int height = 20);
    
    // Getters
    int x() const;
    int y() const;
    int width() const;
    int height() const;
    bool destroyed() const;
    
    // Setters
    void set_x(int x);
    void set_y(int y);
    void set_width(int width);
    void set_height(int height);
    
    // Mark the brick as destroyed
    void destroy();
    
    // Check if a point is inside the brick
    bool contains(int x, int y) const;
};

#endif // BRICK_H