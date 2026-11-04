#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    double position_x;
    double position_y;
    static constexpr double SPEED = 2.0;
    static constexpr double WIDTH = 50.0;
    static constexpr double GAP = 150.0;

public:
    Pipe();
    ~Pipe() = default;
    
    void move();
    void generate();
    double getPosition() const;
    double getYPosition() const;
    static double getSpeed();
    static double getWidth();
    static double getGap();
};

#endif // PIPE_H