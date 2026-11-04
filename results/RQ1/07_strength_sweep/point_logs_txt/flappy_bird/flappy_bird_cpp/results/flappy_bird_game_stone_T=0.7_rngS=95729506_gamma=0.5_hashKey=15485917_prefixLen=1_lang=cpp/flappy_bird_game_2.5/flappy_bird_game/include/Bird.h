#ifndef BIRD_H
#define BIRD_H

class Bird {
private:
    float x_;
    float y_;
    float velocity_;

public:
    Bird(float x = 100.0f, float y = 250.0f);
    
    void flap();
    void fall();
    
    float getX() const;
    float getY() const;
    float getVelocity() const;
};

#endif // BIRD_H