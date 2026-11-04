#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    float x_;
    float y_;
    float width_;
    float height_;
    bool alive_;

public:
    // Constructor with default values
    explicit Brick(float x = 0.0f, float y = 0.0f, float width = 50.0f, float height = 20.0f, bool alive = true);
    
    // Destroy the brick
    void destroy();
    
    // Check if the brick is alive
    bool isAlive() const;
    
    // Getters for brick properties
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    
    // Setters for brick properties
    void setX(float x);
    void setY(float y);
    void setWidth(float width);
    void setHeight(float height);
    void setAlive(bool alive);
};

#endif // BRICK_H