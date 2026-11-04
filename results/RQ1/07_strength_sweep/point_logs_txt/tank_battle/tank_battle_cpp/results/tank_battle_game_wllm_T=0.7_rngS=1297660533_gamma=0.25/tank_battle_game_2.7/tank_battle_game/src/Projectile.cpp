/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Projectile.h"

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 * @param dx The change in x-coordinate per update
 * @param dy The change in y-coordinate per update
 */
Projectile::Projectile(float x, float y, float dx, float dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Moves the projectile to a new position based on its velocity.
 * 
 * Updates the projectile's position using its velocity components.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks if the projectile has collided with a target.
 * 
 * This is a simplified collision detection method. In a real game,
 * this might check against tanks, walls, or other objects.
 * 
 * @param target_x The x-coordinate of the target
 * @param target_y The y-coordinate of the target
 * @param tolerance The acceptable distance for a collision
 * @return True if a collision occurred, false otherwise
 */
bool Projectile::check_collision(float target_x, float target_y, float tolerance) const {
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    float tolerance_squared = tolerance * tolerance;
    return distance_squared <= tolerance_squared;
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Gets the velocity in the x-direction.
 * 
 * @return The x-velocity
 */
float Projectile::get_dx() const {
    return dx_;
}

/**
 * @brief Gets the velocity in the y-direction.
 * 
 * @return The y-velocity
 */
float Projectile::get_dy() const {
    return dy_;
}