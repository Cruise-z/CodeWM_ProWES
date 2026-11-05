#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    float GetHeight() const;
    
private:
    float height_;
    float velocity_;
};

#endif // BIRD_H