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
    bool isDestroyed() const;
    
    // Getters
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
    
    // Setters
    void setX(float x);
    void setY(float y);
    void setWidth(float width);
    void setHeight(float height);
};

#endif // BRICK_H