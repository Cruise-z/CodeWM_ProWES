#ifndef BRICK_H
#define BRICK_H

/**
 * @file Brick.h
 * @brief Header file for the Brick class that represents a brick in the Pong game.
 * 
 * This file declares the Brick class which handles the brick's position,
 * size, and state within the game space.
 */

/**
 * @class Brick
 * @brief Represents a brick entity in the Pong game.
 * 
 * The Brick class manages the brick's properties such as position and dimensions,
 * and provides methods for updating its state during gameplay, including
 * checking if the brick has been destroyed.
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
     * @brief Check if the brick has been destroyed.
     * 
     * @return true if the brick is destroyed, false otherwise
     */
    bool is_destroyed() const;

    /**
     * @brief Destroy the brick.
     * 
     * Marks the brick as destroyed. Once destroyed, the brick should not be
     * considered as part of the active game elements.
     * 
     * @return void
     */
    void destroy();

    /**
     * @brief Get the current X position of the brick.
     * 
     * @return float The X coordinate of the brick
     */
    float get_x() const;

    /**
     * @brief Get the current Y position of the brick.
     * 
     * @return float The Y coordinate of the brick
     */
    float get_y() const;

    /**
     * @brief Get the width of the brick.
     * 
     * @return float The width of the brick
     */
    float get_width() const;

    /**
     * @brief Get the height of the brick.
     * 
     * @return float The height of the brick
     */
    float get_height() const;

    /**
     * @brief Set the position of the brick.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void set_position(float x, float y);
};

#endif // BRICK_H