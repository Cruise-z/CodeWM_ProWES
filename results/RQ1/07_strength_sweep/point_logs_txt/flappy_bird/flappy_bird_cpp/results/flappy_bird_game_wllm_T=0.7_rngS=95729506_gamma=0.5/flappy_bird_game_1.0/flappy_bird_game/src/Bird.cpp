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

/// @file Bird.cpp
/// @brief Implementation file for the Bird class that represents the bird entity in the game.

#include "Bird.h"

/// @brief Constructs a new Bird object.
Bird::Bird() = default;

/// @brief Makes the bird flap its wings.
void Bird::flap() {
    // In a real implementation, this would apply an upward force or change the bird's velocity
    // For now, we'll just indicate that the flap action occurred
}

/// @brief Makes the bird fall due to gravity.
void Bird::fall() {
    // In a real implementation, this would apply gravitational force or change the bird's velocity
    // For now, we'll just indicate that the fall action occurred
}