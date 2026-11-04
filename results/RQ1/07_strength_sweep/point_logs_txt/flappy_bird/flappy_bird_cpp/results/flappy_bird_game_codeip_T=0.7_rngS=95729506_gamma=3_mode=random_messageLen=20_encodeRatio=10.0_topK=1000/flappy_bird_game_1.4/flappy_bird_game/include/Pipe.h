#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_position_;
    float y_position_;
    static constexpr float kPipeSpeed_ = 2.0f;
    static constexpr float kPipeGap_ = 150.0f;
    static constexpr float kPipeWidth_ = 50.0f;

public:
    Pipe();
    void move();
    void generate();
    float get_x_position() const;
    float get_y_position() const;
    static float get_pipe_speed();
    static float get_pipe_gap();
    static float get_pipe_width();
};

#endif // PIPE_H