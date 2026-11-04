#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    double x;
    double y;
    double width;
    double gap;

public:
    Pipe(double x_pos, double y_pos);
    void move();
    double getX() const;
    double getY() const;
    double getWidth() const;
    double getGap() const;
    bool isOffScreen() const;
};

#endif // PIPE_H