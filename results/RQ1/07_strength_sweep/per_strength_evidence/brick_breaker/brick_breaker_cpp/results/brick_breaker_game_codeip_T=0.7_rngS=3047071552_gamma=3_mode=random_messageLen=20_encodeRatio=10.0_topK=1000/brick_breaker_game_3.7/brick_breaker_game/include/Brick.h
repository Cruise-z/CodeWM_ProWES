#ifndef BRICK_H
#define BRICK_H

class Brick {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    bool destroyed_;

public:
    Brick(double x = 0.0, double y = 0.0, double width = 60.0, double height = 20.0);
    
    void destroy();
    void setPosition(double x, double y);
    void setSize(double width, double height);
    
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
    bool isDestroyed() const;
};

#endif // BRICK_H