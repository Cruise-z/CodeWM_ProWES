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

Projectile::Projectile(int x, int y) : position(x, y) {}

void Projectile::move() {
    position.y += MOVE_DISTANCE;
}

bool Projectile::check_collision(int target_x, int target_y) const {
    int dx = position.x - target_x;
    int dy = position.y - target_y;
    int distance_squared = dx * dx + dy * dy;
    return distance_squared <= COLLISION_THRESHOLD * COLLISION_THRESHOLD;
}

Position Projectile::get_position() const {
    return position;
}