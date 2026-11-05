#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    float getPosition() const;
    
private:
    float position_;
    float velocity_;
    static constexpr float kGravity_ = 0.5f;
    static constexpr float kFlapStrength_ = -8.0f;
};

#endif // BIRD_H