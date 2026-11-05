#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    double x;
    double y;
    double width;
    double gap;
    static constexpr double SPEED = 3.0;

public:
    Pipe(double x_pos, double y_pos);
    void move();
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getGap() const;
    bool isOffScreen() const;
    bool hasPassed() const;
    void setPassed(bool passed);
    bool collidesWith(const Pipe& other) const;

private:
    bool passed;
};

#endif // PIPE_H