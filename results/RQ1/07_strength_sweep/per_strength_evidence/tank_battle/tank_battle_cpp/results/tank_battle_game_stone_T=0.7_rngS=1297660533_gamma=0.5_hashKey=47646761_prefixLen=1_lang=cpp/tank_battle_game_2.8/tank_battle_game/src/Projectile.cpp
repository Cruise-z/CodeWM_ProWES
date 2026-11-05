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
#include <iostream>

Projectile::Projectile() {
    // Initialize projectile properties if needed
    std::cout << "Projectile created" << std::endl;
}

void Projectile::move() {
    // Implement projectile movement logic
    std::cout << "Projectile moving..." << std::endl;
}

bool Projectile::check_collision() {
    // Implement collision detection logic
    // For now, returning false to avoid actual collision in this minimal implementation
    std::cout << "Checking for collision..." << std::endl;
    return false;
}