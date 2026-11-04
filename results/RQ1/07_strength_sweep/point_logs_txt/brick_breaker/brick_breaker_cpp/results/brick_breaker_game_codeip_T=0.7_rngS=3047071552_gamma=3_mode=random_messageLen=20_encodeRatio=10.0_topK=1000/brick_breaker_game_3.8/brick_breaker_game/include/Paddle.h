#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    double x;
    double y;
    double width;
    double height;
    double speed;

public:
    Paddle(double startX = 350.0, double startY = 550.0, double paddleWidth = 100.0, double paddleHeight = 10.0, double paddleSpeed = 5.0);
    
    void moveLeft();
    void moveRight();
    void setPosition(double newX, double newY);
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
    double getSpeed() const;
};

#endif // PADDLE_H