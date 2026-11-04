#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    // Detect collision between ball and paddle
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    // Detect collision between ball and brick
    bool detect(const Ball& ball, const Brick& brick) const;
    
    // Detect collision between ball and walls (left, right, top)
    bool detectWallCollision(const Ball& ball) const;
    
    // Handle collision response for ball and paddle
    void handlePaddleCollision(Ball& ball, const Paddle& paddle) const;
    
    // Handle collision response for ball and brick
    void handleBrickCollision(Ball& ball, Brick& brick) const;
};

#endif // COLLISION_H