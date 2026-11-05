#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe(double x, double y);
    ~Pipe();
    
    void move();
    void generate(double x, double y);
    double getX() const;
    double getY() const;
    
private:
    double x_;
    double y_;
    static constexpr double SPEED_ = 3.0;
    static constexpr double WIDTH_ = 50.0;
    static constexpr double GAP_ = 150.0;
};

#endif // PIPE_H