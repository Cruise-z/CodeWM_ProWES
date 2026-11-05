#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    
    double getX() const;
    double getYTop() const;
    double getYBottom() const;
    double getWidth() const;
    bool isOffScreen() const;
    bool hasPassed() const;
    void setPassed(bool passed);
    
private:
    double x_;
    double y_top_;
    double y_bottom_;
    double width_;
    double speed_;
    bool passed_;
    static constexpr double PIPE_WIDTH_ = 50.0;
    static constexpr double PIPE_GAP_ = 150.0;
    static constexpr double PIPE_SPEED_ = 3.0;
};

#endif // PIPE_H