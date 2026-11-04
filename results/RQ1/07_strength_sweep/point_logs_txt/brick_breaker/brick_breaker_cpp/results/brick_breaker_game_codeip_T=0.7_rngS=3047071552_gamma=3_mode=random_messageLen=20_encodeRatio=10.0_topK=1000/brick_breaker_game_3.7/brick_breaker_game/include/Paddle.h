#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    double speed_;

public:
    Paddle(double x = 0.0, double y = 0.0, double width = 80.0, double height = 10.0, double speed = 5.0);
    
    void moveLeft();
    void moveRight();
    void setPosition(double x, double y);
    void setSize(double width, double height);
    void setSpeed(double speed);
    
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
    double getSpeed() const;
};

#endif // PADDLE_H