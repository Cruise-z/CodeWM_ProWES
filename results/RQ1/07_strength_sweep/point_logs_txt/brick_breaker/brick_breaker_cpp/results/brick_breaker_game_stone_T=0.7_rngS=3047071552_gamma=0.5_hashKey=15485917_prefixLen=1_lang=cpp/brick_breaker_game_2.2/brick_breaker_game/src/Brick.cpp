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

#include "Brick.h"

// Constructor implementation
Brick::Brick()
    : is_alive_(true) {}

// Destructor implementation
Brick::~Brick() {}

// Check if the brick is currently alive
bool Brick::isAlive() const {
  return is_alive_;
}

// Destroy the brick
void Brick::destroy() {
  is_alive_ = false;
}