#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    double getPosition() const;
    double getGapPosition() const;
    bool isOffScreen() const;

private:
    double position_;
    double gap_position_;
    static constexpr double SPEED_ = 3.0;
    static constexpr double GAP_SIZE_ = 150.0;
    static constexpr double WIDTH_ = 80.0;
    static constexpr double OFF_SCREEN_THRESHOLD_ = 0.0;
};

#endif // PIPE_H