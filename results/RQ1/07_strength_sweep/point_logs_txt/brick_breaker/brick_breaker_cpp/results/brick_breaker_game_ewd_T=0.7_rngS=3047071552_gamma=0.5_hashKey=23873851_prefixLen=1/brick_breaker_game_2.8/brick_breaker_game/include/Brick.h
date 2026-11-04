#ifndef BRICK_H
#define BRICK_H

class Brick {
public:
    // Constructor with default values
    explicit Brick(int x = 0, int y = 0, int width = 50, int height = 20);
    
    // Destroy the brick
    void destroy();
    
    // Check if the brick is destroyed
    bool is_destroyed() const;
    
    // Getters for brick position
    int get_x() const;
    int get_y() const;
    
    // Getters for brick dimensions
    int get_width() const;
    int get_height() const;

private:
    int x_;         // X coordinate of the brick
    int y_;         // Y coordinate of the brick
    int width_;     // Width of the brick
    int height_;    // Height of the brick
    bool destroyed_; // Whether the brick is destroyed
};

#endif // BRICK_H