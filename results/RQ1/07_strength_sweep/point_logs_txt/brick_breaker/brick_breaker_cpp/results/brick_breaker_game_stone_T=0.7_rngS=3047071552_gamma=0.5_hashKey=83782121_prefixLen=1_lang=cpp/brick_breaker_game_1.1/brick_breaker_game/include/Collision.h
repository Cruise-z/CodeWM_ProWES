#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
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
    
    /**
     * Detects collision between two balls
     * @param ball1 First ball object
     * @param ball2 Second ball object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball1, const Ball& ball2) const;
};

#endif // COLLISION_H