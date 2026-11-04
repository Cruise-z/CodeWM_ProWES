#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_position;
    float y_position;
    float width;
    float gap_size;
    static constexpr float SPEED = 2.0f;

public:
    Pipe();
    void move();
    void generate();
    float get_x_position() const;
    float get_y_position() const;
    float get_width() const;
    float get_gap_size() const;
};

#endif // PIPE_H