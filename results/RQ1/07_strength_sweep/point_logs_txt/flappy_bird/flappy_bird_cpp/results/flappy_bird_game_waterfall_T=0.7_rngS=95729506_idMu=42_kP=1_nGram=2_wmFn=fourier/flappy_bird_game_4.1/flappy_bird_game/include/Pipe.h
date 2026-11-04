#ifndef PIPE_H
#define PIPE_H

class Pipe {
private:
    float x_;
    float y_top_;
    float y_bottom_;
    float width_;
    float height_;
    static constexpr float kPipeSpeed_ = 3.0f;
    static constexpr float kGapSize_ = 150.0f;
    static constexpr float kPipeWidth_ = 80.0f;

public:
    Pipe();
    void move();
    void generate();
    float getX() const;
    float getYTop() const;
    float getYBottom() const;
    float getWidth() const;
    float getHeight() const;
    bool isOffScreen() const;
    bool hasPassed() const;
    void setPassed(bool passed);
    bool collidesWith(const Bird& bird) const;

private:
    void reset();
};

#endif // PIPE_H