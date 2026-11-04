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

Tank::Tank() : x_(0), y_(0) {}

void Tank::move() {
    // Simple movement logic - move right by 1 unit
    x_ += 1;
}

void Tank::fire() {
    // Fire implementation would typically create a projectile
    // For this simple implementation, we'll just log the action
}

void Tank::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

int Tank::getX() const {
    return x_;
}

int Tank::getY() const {
    return y_;
}