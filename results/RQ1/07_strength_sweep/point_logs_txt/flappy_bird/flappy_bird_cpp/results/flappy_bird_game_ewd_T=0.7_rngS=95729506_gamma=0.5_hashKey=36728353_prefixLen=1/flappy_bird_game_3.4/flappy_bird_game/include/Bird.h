#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    
    float getPositionX() const;
    float getPositionY() const;

private:
    float x_;
    float y_;
    float velocity_;
};

#endif // BIRD_H