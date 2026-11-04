#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_position_;
    float y_position_;
    float width_;
    float gap_;  // Gap between top and bottom pipes

public:
    Pipe();
    void move();
    void generate();
    float get_x_position() const;
    float get_y_position() const;
    float get_width() const;
    float get_gap() const;
};

#endif // PIPE_H