#ifndef BRICK_H
#define BRICK_H

#include <string>

/**
 * @brief Brick class represents a brick entity in the game.
 *        It handles the brick's position, size, and destruction state.
 */
class Brick {
public:
    /**
     * @brief Construct a new Brick object with default position and size.
     */
    Brick();

    /**
     * @brief Construct a new Brick object with specified position and size.
     * @param x X position of the brick
     * @param y Y position of the brick
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(float x, float y, float width, float height);

    /**
     * @brief Destroy the Brick object
     */
    ~Brick();

    /**
     * @brief Destroy the brick (mark it as destroyed)
     * @return std::string Destruction status message
     */
    std::string destroy();

    /**
     * @brief Check if the brick is destroyed
     * @return true if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Get the current X position of the brick
     * @return float X position
     */
    float getX() const;

    /**
     * @brief Get the current Y position of the brick
     * @return float Y position
     */
    float getY() const;

    /**
     * @brief Get the width of the brick
     * @return float Width
     */
    float getWidth() const;

    /**
     * @brief Get the height of the brick
     * @return float Height
     */
    float getHeight() const;

    /**
     * @brief Set the X position of the brick
     * @param x New X position
     */
    void setX(float x);

    /**
     * @brief Set the Y position of the brick
     * @param y New Y position
     */
    void setY(float y);

    /**
     * @brief Set the width of the brick
     * @param width New width
     */
    void setWidth(float width);

    /**
     * @brief Set the height of the brick
     * @param height New height
     */
    void setHeight(float height);

private:
    // Brick position
    float x_;
    float y_;

    // Brick dimensions
    float width_;
    float height_;

    // Brick destruction state
    bool destroyed_;
};

#endif // BRICK_H