#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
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
    static constexpr double kPipeWidth_ = 80.0;
    static constexpr double kPipeGap_ = 200.0;
    static constexpr double kPipeSpeed_ = 3.0;
};

#endif // PIPE_H