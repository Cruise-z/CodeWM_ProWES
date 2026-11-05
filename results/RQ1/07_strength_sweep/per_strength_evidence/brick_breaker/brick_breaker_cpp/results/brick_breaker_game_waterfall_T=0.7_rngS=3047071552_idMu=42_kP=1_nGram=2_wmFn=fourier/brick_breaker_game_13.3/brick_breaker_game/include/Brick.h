#ifndef BRICK_H
#define BRICK_H

/**
 * @file Brick.h
 * @brief Header file for the Brick class that represents a brick in the Pong game.
 * 
 * This file declares the Brick class which handles the brick's state,
 * such as whether it's destroyed or not, and provides methods for managing
 * its existence in the game space.
 */

/**
 * @class Brick
 * @brief Represents a brick entity in the Pong game.
 * 
 * The Brick class manages the brick's properties such as position and destruction state,
 * and provides methods for updating its state during gameplay.
 */
class Brick {
private:
    float x_;          ///< X coordinate of the brick's position
    float y_;          ///< Y coordinate of the brick's position
    float width_;      ///< Width of the brick
    float height_;     ///< Height of the brick
    bool destroyed_;   ///< Flag indicating whether the brick has been destroyed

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
     * Marks the brick as destroyed. After this call, the brick should be
     * considered as no longer present in the game.
     * 
     * @return void
     */
    void destroy();

    /**
     * @brief Check if the brick has been destroyed.
     * 
     * @return bool True if the brick is destroyed, false otherwise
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
     * @param x New X coordinate
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the brick.
     * 
     * @param y New Y coordinate
     */
    void setY(float y);

    /**
     * @brief Set the width of the brick.
     * 
     * @param width New width value
     */
    void setWidth(float width);

    /**
     * @brief Set the height of the brick.
     * 
     * @param height New height value
     */
    void setHeight(float height);
};

#endif // BRICK_H