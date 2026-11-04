#ifndef BRICK_H
#define BRICK_H

/**
 * @file Brick.h
 * @brief Header file for the Brick class.
 * 
 * This file declares the Brick class which represents a brick entity
 * in the Pong game. It handles the brick's state and related properties.
 */

/**
 * @struct Position
 * @brief Simple structure to represent a 2D position.
 */
struct Position {
    float x;
    float y;
};

/**
 * @class Brick
 * @brief Represents a brick entity in the Pong game.
 * 
 * The Brick class manages the brick's state (alive/dead) and position.
 * It provides methods to check if the brick is alive and to destroy it.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position.
     * 
     * Initializes the brick at the origin (0, 0) and marks it as alive.
     */
    Brick();

    /**
     * @brief Destroy the brick.
     * 
     * Marks the brick as destroyed (dead). Once destroyed, the brick cannot be revived.
     */
    void destroy();

    /**
     * @brief Check if the brick is currently alive.
     * 
     * @return true If the brick is alive.
     * @return false If the brick has been destroyed.
     */
    bool isAlive() const;

    /**
     * @brief Get the current position of the brick.
     * 
     * @return Position Current position of the brick.
     */
    Position getPosition() const;

private:
    /// Current position of the brick
    Position position_;
    
    /// Whether the brick is alive or destroyed
    bool alive_;
    
    /// Width of the brick
    static constexpr float width_ = 80.0f;
    
    /// Height of the brick
    static constexpr float height_ = 30.0f;
};

#endif // BRICK_H