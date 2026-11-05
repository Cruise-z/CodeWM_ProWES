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
#include "Tank.h"

/**
 * @brief Constructs a new Projectile instance at the specified position with velocity.
 * 
 * @param x The initial x-coordinate of the projectile.
 * @param y The initial y-coordinate of the projectile.
 * @param dx The change in x-coordinate per move.
 * @param dy The change in y-coordinate per move.
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Moves the projectile by its velocity.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Checks if this projectile collides with the given tank.
 * 
 * @param tank The tank to check collision against.
 * @return true if the projectile and tank occupy the same position, false otherwise.
 */
bool Projectile::check_collision(const Tank& tank) const {
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate of the projectile.
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate of the projectile.
 */
int Projectile::get_y() const {
    return y_;
}