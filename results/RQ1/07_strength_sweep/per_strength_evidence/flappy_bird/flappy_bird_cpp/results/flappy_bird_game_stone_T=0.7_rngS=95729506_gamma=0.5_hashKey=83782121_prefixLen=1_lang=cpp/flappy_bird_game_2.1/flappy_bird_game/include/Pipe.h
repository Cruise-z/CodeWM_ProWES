#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    double getX() const;
    double getTopHeight() const;
    double getBottomHeight() const;
    
private:
    double x_;
    double top_height_;
    double bottom_height_;
    static constexpr double kSpeed_ = 3.0;
    static constexpr double kGap_ = 150.0;
    static constexpr double kWidth_ = 50.0;
};

#endif // PIPE_H