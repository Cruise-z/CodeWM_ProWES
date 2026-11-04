#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick with default position (0, 0) and size (50, 20).
 * The brick is initially not destroyed.
 */
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Construct a new Brick object with specified position and size
 * 
 * @param x The x coordinate of the brick's position
 * @param y The y coordinate of the brick's position
 * @param width The width of the brick
 * @param height The height of the brick
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Get the brick's x position
 * 
 * @return float The x coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the brick's y position
 * 
 * @return float The y coordinate of the brick's position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the brick's width
 * 
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the brick's height
 * 
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick should no longer be rendered or collide.
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Set the brick's position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the brick's dimensions
 * 
 * @param width The new width of the brick
 * @param height The new height of the brick
 */
void Brick::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}