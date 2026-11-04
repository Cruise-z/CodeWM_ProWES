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

#include "Tank.h"
#include "Projectile.h"
#include <iostream>

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() {
    // Initialize tank state
    std::cout << "Tank created\n";
}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() {
    std::cout << "Tank destroyed\n";
}

/**
 * @brief Move the tank
 * 
 * This method handles the tank's movement logic.
 */
void Tank::move() {
    std::cout << "Tank moving\n";
    // In a more complex implementation, this would update tank position
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and returns a new projectile.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    std::cout << "Tank firing\n";
    // Create and return a new projectile
    return new Projectile();
}