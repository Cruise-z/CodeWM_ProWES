#ifndef BRICK_H
#define BRICK_H

/**
 * @file Brick.h
 * @brief Header file for the Brick class that represents a brick in the Pong game.
 */

/**
 * @class Brick
 * @brief Represents a brick entity in the Pong game.
 * 
 * This class encapsulates the state and behavior of a brick,
 * including its position, dimensions, and destruction status.
 */
class Brick {
private:
    float x_;          ///< X coordinate of the brick's position
    float y_;          ///< Y coordinate of the brick's position
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool destroyed_;   ///< Status indicating whether the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object with default parameters.
     */
    Brick();

    /**
     * @brief Destroy the Brick object.
     */
    ~Brick() = default;

    /**
     * @brief Destroy the brick.
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be
     * rendered or considered in collision detection.
     */
    void destroy();

    /**
     * @brief Check if the brick is destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Get the current X position of the brick.
     * 
     * @return float The X coordinate of the brick
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick.
     * 
     * @return float The Y coordinate of the brick
     */
    float getY() const;

    /**
     * @brief Get the width of the brick.
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick.
     * 
     * @return float The height of the brick
     */
    float getHeight() const;

    /**
     * @brief Set the X position of the brick.
     * 
     * @param x The new X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the brick.
     * 
     * @param y The new Y coordinate
     */
    void setY(float y);

    /**
     * @brief Reset the brick to its initial state.
     * 
     * Restores the brick to an undestroyed state at its initial position.
     */
    void reset();
};

#endif // BRICK_H