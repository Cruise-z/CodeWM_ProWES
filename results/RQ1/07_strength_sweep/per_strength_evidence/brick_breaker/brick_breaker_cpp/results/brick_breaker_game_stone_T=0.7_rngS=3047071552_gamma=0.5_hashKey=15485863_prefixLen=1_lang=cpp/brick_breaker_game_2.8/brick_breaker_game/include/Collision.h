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
    
    // Detect collision between ball and paddle
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    // Detect collision between ball and brick
    bool detect(const Ball& ball, const Brick& brick) const;
    
    // Detect collision between ball and walls (left, right, top)
    bool detect_wall_collision(const Ball& ball) const;
    
    // Handle collision response for ball and paddle
    void handle_paddle_collision(Ball& ball, const Paddle& paddle) const;
    
    // Handle collision response for ball and brick
    void handle_brick_collision(Ball& ball, Brick& brick) const;
};

#endif // COLLISION_H