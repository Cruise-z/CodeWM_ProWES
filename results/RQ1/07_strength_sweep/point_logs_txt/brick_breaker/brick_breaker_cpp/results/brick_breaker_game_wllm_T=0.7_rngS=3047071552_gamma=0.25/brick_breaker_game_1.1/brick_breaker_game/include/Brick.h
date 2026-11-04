#ifndef BRICK_H
#define BRICK_H

class Brick {
public:
    // Constructor with default values
    Brick(int x = 0, int y = 0, int width = 50, int height = 20, bool destroyed = false);
    
    // Destructor
    ~Brick() = default;
    
    // Destroy the brick
    void destroy();
    
    // Check if the brick is destroyed
    bool isDestroyed() const;
    
    // Getters for brick position
    int getX() const;
    int getY() const;
    
    // Getters for brick dimensions
    int getWidth() const;
    int getHeight() const;

private:
    int x_;      // X coordinate of the brick
    int y_;      // Y coordinate of the brick
    int width_;  // Width of the brick
    int height_; // Height of the brick
    bool destroyed_; // Whether the brick is destroyed
};

#endif // BRICK_H