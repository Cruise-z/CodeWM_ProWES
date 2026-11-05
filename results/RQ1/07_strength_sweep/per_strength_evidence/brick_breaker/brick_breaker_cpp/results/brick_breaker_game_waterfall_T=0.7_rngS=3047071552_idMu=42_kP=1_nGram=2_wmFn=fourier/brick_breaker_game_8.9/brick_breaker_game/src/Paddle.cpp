/*
 * Paddle.cpp
 *
 * Implementation file for the Paddle class which represents the player's paddle.
 * This file contains the paddle's position, movement logic, and boundary checking.
 */

#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default size and position.
 */
Paddle::Paddle() : x_(100.0f), y_(200.0f), width_(10.0f), height_(50.0f) {}

/**
 * @brief Construct a new Paddle object with specified position and default size.
 *
 * @param x Initial X position
 * @param y Initial Y position
 */
Paddle::Paddle(float x, float y) 
    : x_(x), y_(y), width_(10.0f), height_(50.0f) {}

/**
 * @brief Construct a new Paddle object with specified position and size.
 *
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Width of the paddle
 * @param height Height of the paddle
 */
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

/**
 * @brief Move the paddle upward.
 *
 * @param distance Distance to move upward
 */
void Paddle::moveUp(float distance) {
    y_ -= distance;
}

/**
 * @brief Move the paddle downward.
 *
 * @param distance Distance to move downward
 */
void Paddle::moveDown(float distance) {
    y_ += distance;
}

/**
 * @brief Get the current X position of the paddle.
 *
 * @return float X position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle.
 *
 * @return float Y position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle.
 *
 * @return float Width
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle.
 *
 * @return float Height
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the X position of the paddle.
 *
 * @param x New X position
 */
void Paddle::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the paddle.
 *
 * @param y New Y position
 */
void Paddle::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the width of the paddle.
 *
 * @param width New width
 */
void Paddle::setWidth(float width) {
    width_ = width;
}

/**
 * @brief Set the height of the paddle.
 *
 * @param height New height
 */
void Paddle::setHeight(float height) {
    height_ = height;
}