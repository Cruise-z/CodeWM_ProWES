#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    double x_;
    double y_;
    double width_;
    double height_;

public:
    Pipe(double x, double y, double width);
    void move();
    double GetX() const;
    double GetY() const;
    double GetWidth() const;
    double GetHeight() const;
    bool IsOffScreen() const;
    void GenerateNextPipe(double pipe_gap, double screen_width, double min_pipe_height, double max_pipe_height);
};

#endif // PIPE_H