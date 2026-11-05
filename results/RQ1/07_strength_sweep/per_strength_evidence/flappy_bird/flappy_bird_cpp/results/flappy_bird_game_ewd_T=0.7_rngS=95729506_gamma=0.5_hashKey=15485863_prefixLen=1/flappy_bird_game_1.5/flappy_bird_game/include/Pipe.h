#ifndef PIPE_H
#define PIPE_H

class Pipe {
public:
    Pipe();
    ~Pipe();
    
    void move();
    void generate(float x_position);
    float GetX() const;
    float GetTopHeight() const;
    float GetBottomHeight() const;
    bool IsOffScreen() const;

private:
    float x_;
    float top_height_;
    float bottom_height_;
    static constexpr float kPipeWidth_ = 50.0f;
    static constexpr float kPipeGap_ = 150.0f;
    static constexpr float kPipeSpeed_ = 3.0f;
};

#endif // PIPE_H