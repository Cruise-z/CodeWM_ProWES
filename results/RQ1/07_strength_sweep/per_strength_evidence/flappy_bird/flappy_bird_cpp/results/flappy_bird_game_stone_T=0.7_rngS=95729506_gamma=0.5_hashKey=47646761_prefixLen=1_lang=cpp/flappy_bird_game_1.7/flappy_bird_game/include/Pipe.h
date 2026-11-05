#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    double x;
    double topHeight;
    double bottomY;
    static constexpr double SPEED = 3.0;
    static constexpr double WIDTH = 80.0;
    static constexpr double GAP = 200.0;

public:
    Pipe();
    void move();
    void generate();
    double getX() const;
    double getTopHeight() const;
    double getBottomY() const;
    double getWidth() const;
    bool isOffScreen() const;
    bool hasPassed() const;
};

#endif // PIPE_H