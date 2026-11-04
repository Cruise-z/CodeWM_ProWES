/*
 * Brick.cpp
 *
 * Implementation of the Brick class which represents a breakable brick in the game.
 * This file manages the brick's position, health, and destruction state.
 */

#include "Brick.h"

/**
 * @brief Construct a new Brick object at the specified position with default health.
 *
 * @param x Initial X position
 * @param y Initial Y position
 */
Brick::Brick(float x, float y) : x_(x), y_(y), health_(1) {}

/**
 * @brief Construct a new Brick object at the specified position with specified health.
 *
 * @param x Initial X position
 * @param y Initial Y position
 * @param health Initial health points
 */
Brick::Brick(float x, float y, int health) : x_(x), y_(y), health_(health) {}

/**
 * @brief Destroy the brick by reducing its health.
 *
 * Decreases the brick's health by 1. If health reaches 0, the brick is considered destroyed.
 */
void Brick::destroy() {
    if (health_ > 0) {
        health_--;
    }
}

/**
 * @brief Check if the brick is still alive (has health > 0).
 *
 * @return true if the brick is alive, false otherwise
 */
bool Brick::isAlive() const {
    return health_ > 0;
}

/**
 * @brief Get the current X position of the brick.
 *
 * @return float X position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick.
 *
 * @return float Y position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the current health of the brick.
 *
 * @return int Health points
 */
int Brick::getHealth() const {
    return health_;
}

/**
 * @brief Set the X position of the brick.
 *
 * @param x New X position
 */
void Brick::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the Y position of the brick.
 *
 * @param y New Y position
 */
void Brick::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the health of the brick.
 *
 * @param health New health points
 */
void Brick::setHealth(int health) {
    health_ = health;
}