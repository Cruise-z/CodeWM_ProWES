#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_position_;
    float y_position_;
    float width_;
    float gap_size_;

public:
    Pipe();
    ~Pipe() = default;
    
    void move();
    void generate(float x_position, float y_position, float gap_size);
    float get_x_position() const;
    float get_y_position() const;
    float get_width() const;
    float get_gap_size() const;
};

#endif // PIPE_H