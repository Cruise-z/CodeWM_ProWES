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
 * The Brick class manages the brick's position, health, and destruction state.
 * A brick can be destroyed when hit by the ball.
 */
class Brick {
private:
    float x_;      ///< X coordinate of the brick's position
    float y_;      ///< Y coordinate of the brick's position
    int health_;   ///< Health points of the brick (determines how many hits it takes to destroy)

public:
    /**
     * @brief Construct a new Brick object with default position and health.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified position and health.
     *
     * @param x Initial X position
     * @param y Initial Y position
     * @param health Initial health points
     */
    Brick(float x, float y, int health);

    /**
     * @brief Destroy the brick.
     *
     * Reduces the brick's health and marks it as destroyed if health reaches zero.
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