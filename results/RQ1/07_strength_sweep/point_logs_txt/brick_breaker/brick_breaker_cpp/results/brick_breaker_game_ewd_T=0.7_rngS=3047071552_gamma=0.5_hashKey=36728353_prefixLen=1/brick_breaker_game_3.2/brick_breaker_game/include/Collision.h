#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    Collision();
    ~Collision();
    
    /**
     * Detects collision between ball and paddle
     * @param ball The ball object
     * @param paddle The paddle object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    /**
     * Detects collision between ball and brick
     * @param ball The ball object
     * @param brick The brick object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

private:
    // Helper method to check if two rectangles overlap
    bool checkRectangleOverlap(float x1, float y1, float w1, float h1,
                              float x2, float y2, float w2, float h2) const;
};

#endif // COLLISION_H