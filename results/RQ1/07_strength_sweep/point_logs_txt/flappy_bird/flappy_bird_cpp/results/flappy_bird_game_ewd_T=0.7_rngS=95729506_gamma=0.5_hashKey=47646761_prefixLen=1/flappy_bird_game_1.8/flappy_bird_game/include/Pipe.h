#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    void move();
    void generate();
    bool isOffScreen() const;
    double getXPosition() const;
    double getGapPosition() const;

private:
    double x_position_;
    double gap_position_;
    static constexpr double SPEED_ = 2.0;
    static constexpr double GAP_HEIGHT_ = 150.0;
    static constexpr double PIPE_WIDTH_ = 50.0;
    static constexpr double SCREEN_WIDTH_ = 800.0;
};

#endif // PIPE_H