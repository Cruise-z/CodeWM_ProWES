#ifndef BRICK_H
#define BRICK_H

class Brick {
public:
    // Constructor with default values
    Brick(float x = 0.0f, float y = 0.0f, float width = 50.0f, float height = 20.0f, bool destroyed = false);
    
    // Destructor
    ~Brick() = default;
    
    // Destroy the brick
    void destroy();
    
    // Check if the brick is destroyed
    bool isDestroyed() const;
    
    // Getters for brick position
    float getX() const;
    float getY() const;
    
    // Getters for brick dimensions
    float getWidth() const;
    float getHeight() const;
    
    // Setters for brick position
    void setX(float x);
    void setY(float y);
    
    // Setters for brick dimensions
    void setWidth(float width);
    void setHeight(float height);

private:
    float x_;      // X coordinate of the brick
    float y_;      // Y coordinate of the brick
    float width_;  // Width of the brick
    float height_; // Height of the brick
    bool destroyed_; // Whether the brick is destroyed
};

#endif // BRICK_H