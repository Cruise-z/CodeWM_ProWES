#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    // Default constructor
    Collision() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Collision(const Collision&) = delete;
    Collision& operator=(const Collision&) = delete;
    
    // Destructor
    ~Collision() = default;
    
    // Detect collision between ball and paddle
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    // Detect collision between ball and brick
    bool detect(const Ball& ball, const Brick& brick) const;
    
    // Detect collision between ball and walls (left, right, top)
    bool detect_wall_collision(const Ball& ball) const;
};

#endif // COLLISION_H