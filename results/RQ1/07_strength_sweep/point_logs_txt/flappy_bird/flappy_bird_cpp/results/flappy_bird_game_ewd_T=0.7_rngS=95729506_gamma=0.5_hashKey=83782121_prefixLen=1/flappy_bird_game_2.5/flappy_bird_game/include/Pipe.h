#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate();
    bool isOffScreen() const;
    double getX() const;
    double getYTop() const;
    double getYBottom() const;
    double getWidth() const;

private:
    double x_;
    double y_top_;
    double y_bottom_;
    double width_;
    double speed_;
    bool passed_;
};

#endif // PIPE_H