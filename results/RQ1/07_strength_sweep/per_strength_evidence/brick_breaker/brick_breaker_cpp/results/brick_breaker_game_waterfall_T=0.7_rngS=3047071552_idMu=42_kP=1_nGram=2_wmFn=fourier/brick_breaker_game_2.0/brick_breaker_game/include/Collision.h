#ifndef COLLISION_H
#define COLLISION_H

/// @brief Collision class handles collision detection between game entities
class Collision {
public:
    /// @brief Detect collision between two game entities
    /// @param entity1 First entity
    /// @param entity2 Second entity
    /// @return True if collision detected, false otherwise
    bool detect(const Ball& entity1, const Ball& entity2) const;

    /// @brief Detect collision between ball and paddle
    /// @param ball The ball entity
    /// @param paddle The paddle entity
    /// @return True if collision detected, false otherwise
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /// @brief Detect collision between ball and brick
    /// @param ball The ball entity
    /// @param brick The brick entity
    /// @return True if collision detected, false otherwise
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif // COLLISION_H