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
    Brick();
    ~Brick() = default;
    
    void setPosition(int x, int y);
    void setDimensions(int width, int height);
    void destroy();
    
    int getPositionX() const;
    int getPositionY() const;
    int getWidth() const;
    int getHeight() const;
    bool isDestroyed() const;
};

#endif // BRICK_H