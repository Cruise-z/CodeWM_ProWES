#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    double x;
    double y;
    double width;
    double height;
    bool destroyed;

public:
    Brick(double startX = 0.0, double startY = 0.0, double brickWidth = 50.0, double brickHeight = 20.0);
    
    void destroy();
    bool isDestroyed() const;
    void setPosition(double newX, double newY);
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
};

#endif // BRICK_H