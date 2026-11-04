#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    double velocity_;

public:
    // Constructor with default values
    explicit Paddle(double x = 0.0, double y = 0.0, double width = 100.0, 
                    double height = 20.0, double velocity = 5.0);

    // Getters
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getHeight() const;
    double getVelocity() const;

    // Setters
    void setX(double x);
    void setY(double y);
    void setWidth(double width);
    void setHeight(double height);
    void setVelocity(double velocity);

    // Move the paddle left
    void moveLeft();

    // Move the paddle right
    void moveRight();

    // Reset the paddle to its initial position
    void reset();
};

#endif // PADDLE_H