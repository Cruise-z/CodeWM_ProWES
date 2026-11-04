#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe() = default;
    
    void move();
    void generate();
    
    double get_x_position() const;
    double get_top_height() const;
    double get_bottom_height() const;
    bool get_passed() const;

private:
    double x_position_;
    double top_height_;
    double bottom_height_;
    bool passed_;
    static constexpr double SPEED_ = 3.0;
    static constexpr double GAP_ = 150.0;
    static constexpr double PIPE_WIDTH_ = 80.0;
};

#endif // PIPE_H