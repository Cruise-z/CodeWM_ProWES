#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
    // Getters for testing purposes
    double getX() const;
    double getYTop() const;
    double getYBottom() const;
    bool getPassed() const;

private:
    double x_;
    double y_top_;
    double y_bottom_;
    double width_;
    double speed_;
    bool passed_;
    static constexpr double pipe_width_ = 50.0;
    static constexpr double gap_size_ = 150.0;
    static constexpr double pipe_speed_ = 3.0;
};

#endif // PIPE_H