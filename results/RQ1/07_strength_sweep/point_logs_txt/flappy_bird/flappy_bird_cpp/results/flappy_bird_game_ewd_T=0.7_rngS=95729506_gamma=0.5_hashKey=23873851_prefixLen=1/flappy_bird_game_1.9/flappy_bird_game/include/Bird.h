#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    float GetPosition() const;

private:
    float position_;
    float velocity_;
    static constexpr float kGravity = 0.5f;
    static constexpr float kLift = -8.0f;
};

#endif // BIRD_H