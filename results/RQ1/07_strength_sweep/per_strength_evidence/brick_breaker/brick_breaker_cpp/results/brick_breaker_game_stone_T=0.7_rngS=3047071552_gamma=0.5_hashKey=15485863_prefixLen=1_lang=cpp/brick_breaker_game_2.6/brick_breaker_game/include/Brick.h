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
    // Constructor with default values
    explicit Brick(double x = 0.0, double y = 0.0, double width = 80.0, 
                   double height = 20.0, bool destroyed = false);

    // Getters
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
    bool isDestroyed() const;

    // Setters
    void setX(double x);
    void setY(double y);
    void setWidth(double width);
    void setHeight(double height);
    void setDestroyed(bool destroyed);

    // Destroy the brick
    void destroy();

    // Reset the brick to its original state
    void reset(double x, double y);
};

#endif // BRICK_H