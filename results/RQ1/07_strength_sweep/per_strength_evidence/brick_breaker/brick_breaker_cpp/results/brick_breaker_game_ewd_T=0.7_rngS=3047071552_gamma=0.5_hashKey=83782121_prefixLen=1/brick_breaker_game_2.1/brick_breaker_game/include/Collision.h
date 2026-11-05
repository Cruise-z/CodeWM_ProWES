#ifndef COLLISION_H
#define COLLISION_H

class Ball;
class Paddle;
class Brick;

class Collision {
public:
    /**
     * Detects collision between ball and paddle
     * @param ball reference to ball object
     * @param paddle reference to paddle object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;
    
    /**
     * Detects collision between ball and brick
     * @param ball reference to ball object
     * @param brick reference to brick object
     * @return true if collision detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H