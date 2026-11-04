#ifndef COLLISION_H
#define COLLISION_H

/// @brief Collision class handles collision detection between game entities
class Collision {
public:
    /// @brief Detect collision between two game entities
    /// @param ball The ball entity
    /// @param paddle The paddle entity
    /// @return True if collision occurs, false otherwise
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /// @brief Detect collision between ball and brick
    /// @param ball The ball entity
    /// @param brick The brick entity
    /// @return True if collision occurs, false otherwise
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H