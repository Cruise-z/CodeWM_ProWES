#include "Tank.h"

/**
 * @brief Construct a new Tank object at origin (0, 0)
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(int x, int y) : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current x position of the tank
 * 
 * @return int Current x position
 */
int Tank::get_position_x() const {
    return x_;
}

/**
 * @brief Get the current y position of the tank
 * 
 * @return int Current y position
 */
int Tank::get_position_y() const {
    return y_;
}