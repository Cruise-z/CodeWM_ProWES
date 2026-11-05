#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_top_;
    float y_bottom_;
    float width_;
    float speed_;

public:
    Pipe();
    ~Pipe() = default;
    
    void move();
    void generate(float window_width, float window_height);
    float getX() const;
    float getYTop() const;
    float getYBottom() const;
    float getWidth() const;
    bool isOffScreen() const;
    bool hasPassed() const;
    void setPassed(bool passed);
    void reset();

private:
    static constexpr float PIPE_WIDTH = 50.0f;
    static constexpr float PIPE_GAP = 150.0f;
    static constexpr float PIPE_SPEED = 3.0f;
};

#endif // PIPE_H