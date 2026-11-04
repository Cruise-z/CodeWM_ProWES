#ifndef BRICK_H
#define BRICK_H

#include <string>

/**
 * @brief Brick class represents a brick entity in the game.
 *        It handles the brick's position, state, and related properties.
 */
class Brick {
private:
    double x_;          ///< X coordinate of the brick's position
    double y_;          ///< Y coordinate of the brick's position
    double width_;      ///< Width of the brick
    double height_;     ///< Height of the brick
    bool destroyed_;    ///< State indicating if the brick is destroyed

public:
    /**
     * @brief Construct a new Brick object with default parameters
     */
    Brick();

    /**
     * @brief Destroy the Brick object
     */
    ~Brick() = default;

    /**
     * @brief Get the current X position of the brick
     * @return double X coordinate
     */
    double getX() const;

    /**
     * @brief Get the current Y position of the brick
     * @return double Y coordinate
     */
    double getY() const;

    /**
     * @brief Set the position of the brick
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Get the width of the brick
     * @return double Width
     */
    double getWidth() const;

    /**
     * @brief Set the width of the brick
     * @param width New width value
     */
    void setWidth(double width);

    /**
     * @brief Get the height of the brick
     * @return double Height
     */
    double getHeight() const;

    /**
     * @brief Set the height of the brick
     * @param height New height value
     */
    void setHeight(double height);

    /**
     * @brief Destroy the brick
     * @return std::string Status message
     */
    std::string destroy();

    /**
     * @brief Check if the brick is destroyed
     * @return bool True if destroyed, false otherwise
     */
    bool isDestroyed() const;
};

#endif // BRICK_H