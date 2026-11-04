#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    // Default constructor
    Collision() = default;
    
    // Destructor
    ~Collision() = default;
    
    // Collision detection between ball and paddle
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    // Collision detection between ball and brick
    bool detect(const Ball& ball, const Brick& brick) const;
    
    // Collision detection between ball and walls (left, right, top)
    bool detectWallCollision(const Ball& ball, float screenWidth, float screenHeight) const;
};

#endif // COLLISION_H