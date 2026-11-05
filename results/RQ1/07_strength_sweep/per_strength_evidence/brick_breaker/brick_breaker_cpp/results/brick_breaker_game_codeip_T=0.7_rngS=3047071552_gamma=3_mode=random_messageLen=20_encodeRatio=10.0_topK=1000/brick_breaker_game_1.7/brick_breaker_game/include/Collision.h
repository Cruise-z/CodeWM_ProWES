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
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    /**
     * Detects collision between ball and brick
     * @param ball The ball object
     * @param brick The brick object
     * @return true if collision occurs, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
    
    /**
     * Resolves collision between ball and paddle
     * @param ball The ball object
     * @param paddle The paddle object
     */
    void resolve(Ball& ball, const Paddle& paddle) const;
    
    /**
     * Resolves collision between ball and brick
     * @param ball The ball object
     * @param brick The brick object
     */
    void resolve(Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H