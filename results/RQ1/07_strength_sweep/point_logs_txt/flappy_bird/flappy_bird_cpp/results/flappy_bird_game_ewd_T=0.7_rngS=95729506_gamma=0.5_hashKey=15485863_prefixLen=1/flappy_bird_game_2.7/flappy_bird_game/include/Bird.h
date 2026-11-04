#ifndef BIRD_H
#define BIRD_H

class Bird {
public:
    Bird();
    ~Bird();
    
    void flap();
    void fall();
    int GetPosition() const;
    
private:
    int position_;
    static constexpr int kGravity = 1;
    static constexpr int kLift = -10;
};

#endif // BIRD_H