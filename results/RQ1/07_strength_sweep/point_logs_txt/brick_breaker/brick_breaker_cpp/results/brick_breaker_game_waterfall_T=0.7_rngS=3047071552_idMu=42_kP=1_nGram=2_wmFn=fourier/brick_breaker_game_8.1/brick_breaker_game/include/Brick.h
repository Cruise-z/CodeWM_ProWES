/*
 * Brick.h
 *
 * Header file for the Brick class which represents a breakable brick in the game.
 * This class manages the brick's position, health, and destruction state.
 */

#ifndef BRICK_H
#define BRICK_H

/**
 * @brief Class representing a breakable brick in the game.
 *
 * The Brick class manages the brick's position, health, and destruction state
 * within the Pong game.
 */
class Brick {
private:
    float x_;      ///< X coordinate of the brick's position
    float y_;      ///< Y coordinate of the brick's position
    int health_;   ///< Health points of the brick (determines when it's destroyed)

public:
    /**
     * @brief Construct a new Brick object at the specified position with default health.
     *
     * @param x Initial X position
     * @param y Initial Y position
     */
    explicit Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Construct a new Brick object at the specified position with specified health.
     *
     * @param x Initial X position
     * @param y Initial Y position
     * @param health Initial health points
     */
    Brick(float x, float y, int health);

    /**
     * @brief Destroy the brick by reducing its health.
     *
     * Decreases the brick's health by 1. If health reaches 0, the brick is considered destroyed.
     */
    void destroy();

    /**
     * @brief Check if the brick is still alive (has health > 0).
     *
     * @return true if the brick is alive, false otherwise
     */
    bool isAlive() const;

    /**
     * @brief Get the current X position of the brick.
     *
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick.
     *
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the current health of the brick.
     *
     * @return int Health points
     */
    int getHealth() const;

    /**
     * @brief Set the X position of the brick.
     *
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the brick.
     *
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the health of the brick.
     *
     * @param health New health points
     */
    void setHealth(int health);
};

#endif // BRICK_H