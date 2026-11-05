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
};

#endif // BIRD_H