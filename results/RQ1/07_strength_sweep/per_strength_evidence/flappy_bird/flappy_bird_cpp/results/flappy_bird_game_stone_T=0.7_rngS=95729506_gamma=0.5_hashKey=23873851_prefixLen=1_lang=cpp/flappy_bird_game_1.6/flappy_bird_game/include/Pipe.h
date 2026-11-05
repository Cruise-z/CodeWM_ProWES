#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe(double x, double y, double gap);
    ~Pipe();
    
    void move();
    void generate(double x, double y, double gap);
    double getX() const;
    double getY() const;
    double getGap() const;
    
private:
    double x_;
    double y_;
    double gap_;
    static constexpr double kSpeed_ = 3.0;
};

#endif // PIPE_H