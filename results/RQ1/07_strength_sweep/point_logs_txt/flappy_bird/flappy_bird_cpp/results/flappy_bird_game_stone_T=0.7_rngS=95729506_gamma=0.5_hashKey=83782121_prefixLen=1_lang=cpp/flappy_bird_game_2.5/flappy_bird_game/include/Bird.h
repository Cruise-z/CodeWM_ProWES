#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float position_y_;
    float velocity_y_;

public:
    Bird();
    ~Bird() = default;
    
    void flap();
    void fall();
    float getPosition() const;
    float getVelocity() const;
};

#endif // BIRD_H