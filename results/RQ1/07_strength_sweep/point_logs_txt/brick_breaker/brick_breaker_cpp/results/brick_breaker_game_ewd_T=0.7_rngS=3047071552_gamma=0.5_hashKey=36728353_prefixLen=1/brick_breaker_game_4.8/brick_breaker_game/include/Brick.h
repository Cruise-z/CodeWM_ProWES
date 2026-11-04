#ifndef BRICK_H
#define BRICK_H

class Brick {
public:
    // Constructor with default position and status
    Brick();
    
    // Destroy the brick
    void destroy();
    
    // Check if the brick is destroyed
    bool isDestroyed() const;
    
    // Get the current x position of the brick
    float getX() const;
    
    // Get the current y position of the brick
    float getY() const;
    
    // Set the position of the brick
    void setPosition(float x, float y);
    
    // Get the width of the brick
    float getWidth() const;
    
    // Get the height of the brick
    float getHeight() const;

private:
    float x_;           // Current x position
    float y_;           // Current y position
    float width_;       // Width of the brick
    float height_;      // Height of the brick
    bool destroyed_;    // Flag indicating if the brick is destroyed
};

#endif // BRICK_H