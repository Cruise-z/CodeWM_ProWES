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
};

#endif // BIRD_H