#ifndef BRICK_H
#define BRICK_H

#include <string>

/**
 * @brief Brick class represents a brick entity in the game.
 *        It handles the brick's position, state, and destruction.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and state.
     * @param x The initial x coordinate of the brick
     * @param y The initial y coordinate of the brick
     */
    Brick(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Check if the brick is destroyed.
     * @return true if the brick is destroyed, false otherwise
     */
    bool is_destroyed() const;

    /**
     * @brief Destroy the brick.
     * @return std::string Status message indicating the result of the destruction
     */
    std::string destroy();

    /**
     * @brief Get the current x position of the brick.
     * @return float The x coordinate of the brick
     */
    float get_x() const;

    /**
     * @brief Get the current y position of the brick.
     * @return float The y coordinate of the brick
     */
    float get_y() const;

    /**
     * @brief Set the x position of the brick.
     * @param x The new x coordinate
     */
    void set_x(float x);

    /**
     * @brief Set the y position of the brick.
     * @param y The new y coordinate
     */
    void set_y(float y);

    /**
     * @brief Get the width of the brick.
     * @return float The width of the brick
     */
    float get_width() const;

    /**
     * @brief Get the height of the brick.
     * @return float The height of the brick
     */
    float get_height() const;

private:
    // Brick position
    float x_;
    float y_;

    // Brick dimensions
    float width_;
    float height_;

    // Brick state
    bool destroyed_;
};

#endif // BRICK_H