#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    float x;
    float y;
    float width;
    float height;
    bool alive;

public:
    Brick(float x = 0.0f, float y = 0.0f, float width = 80.0f, float height = 30.0f);
    
    void destroy();
    bool isAlive() const;
    float getX() const;
    float getY() const;
    float getWidth() const;
    float getHeight() const;
};

#endif // BRICK_H