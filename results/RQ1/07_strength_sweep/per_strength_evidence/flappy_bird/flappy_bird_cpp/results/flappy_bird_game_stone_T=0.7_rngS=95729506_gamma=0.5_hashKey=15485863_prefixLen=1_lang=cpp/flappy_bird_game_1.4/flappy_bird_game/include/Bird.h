#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float height_;
    float velocity_;

public:
    Bird();
    ~Bird() = default;
    
    void flap();
    void fall();
    float GetHeight() const;
    float GetVelocity() const;
};

#endif // BIRD_H