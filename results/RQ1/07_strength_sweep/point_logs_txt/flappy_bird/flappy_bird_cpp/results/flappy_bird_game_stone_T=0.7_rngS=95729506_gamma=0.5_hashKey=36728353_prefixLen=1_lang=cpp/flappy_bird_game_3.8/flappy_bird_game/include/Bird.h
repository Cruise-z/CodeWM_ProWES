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
};

#endif // BIRD_H