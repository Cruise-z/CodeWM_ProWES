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
    
    // Handle collision response for ball and paddle
    void respond_to_paddle_collision(Ball& ball, const Paddle& paddle) const;
    
    // Handle collision response for ball and brick
    void respond_to_brick_collision(Ball& ball, const Brick& brick) const;

private:
    // Helper method to check if two rectangles overlap
    bool check_rectangle_overlap(int x1, int y1, int w1, int h1, 
                                 int x2, int y2, int w2, int h2) const;
};

#endif // COLLISION_H