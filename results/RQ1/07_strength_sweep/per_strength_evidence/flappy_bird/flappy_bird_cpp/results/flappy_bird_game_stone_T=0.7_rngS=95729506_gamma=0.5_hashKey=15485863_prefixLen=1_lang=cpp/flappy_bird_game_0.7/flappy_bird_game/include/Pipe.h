#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
    // Get pipe position (for testing purposes)
    double getPosition() const;
    
    // Check if pipe has passed the bird (for scoring)
    bool hasPassedBird() const;

private:
    double x_position_;
    double y_position_;
    double width_;
    double gap_;
    bool passed_bird_;
    static constexpr double SPEED_ = 3.0;
    static constexpr double PIPE_WIDTH_ = 50.0;
    static constexpr double GAP_SIZE_ = 150.0;
};

#endif // PIPE_H