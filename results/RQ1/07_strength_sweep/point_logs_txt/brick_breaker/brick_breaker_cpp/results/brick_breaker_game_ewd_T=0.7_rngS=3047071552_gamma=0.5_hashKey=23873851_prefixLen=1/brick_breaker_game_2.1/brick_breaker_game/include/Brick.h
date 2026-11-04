#ifndef BRICK_H
#define BRICK_H

class Brick {
public:
    Brick() = default;
    virtual ~Brick() = default;
    
    // Destroy the brick
    virtual void destroy();
    
    // Check if the brick is destroyed
    virtual bool isDestroyed() const;
    
    // Get the current x position of the brick
    virtual float getX() const;
    
    // Get the current y position of the brick
    virtual float getY() const;
    
    // Set the x position of the brick
    virtual void setX(float x);
    
    // Set the y position of the brick
    virtual void setY(float y);
    
    // Get the width of the brick
    virtual float getWidth() const;
    
    // Get the height of the brick
    virtual float getHeight() const;
    
    // Set the width of the brick
    virtual void setWidth(float width);
    
    // Set the height of the brick
    virtual void setHeight(float height);

private:
    float x_ = 0.0f;     // x position
    float y_ = 0.0f;     // y position
    float width_ = 80.0f;   // width of brick
    float height_ = 20.0f;   // height of brick
    bool destroyed_ = false; // whether the brick is destroyed
};

#endif // BRICK_H