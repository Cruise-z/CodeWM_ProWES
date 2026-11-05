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

#include "Food.h"

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food as inactive and sets default properties.
 */
Food::Food() : is_active_(false) {
    // Initialize position to invalid coordinates
    position_ = Position{-1, -1};
}

/**
 * @brief Generates food at the specified position.
 * 
 * Makes the food active and places it at the given position.
 * 
 * @param position The position where the food should be generated.
 */
void Food::generate(const Position& position) {
    is_active_ = true;
    position_ = position;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as inactive, removing it from the game grid.
 */
void Food::consume() {
    is_active_ = false;
    // Optionally reset position to invalid state
    position_ = Position{-1, -1};
}

/**
 * @brief Checks if the food is currently active.
 * 
 * @return true if the food is active, false otherwise.
 */
bool Food::is_active() const {
    return is_active_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The Position of the food, or an invalid position if inactive.
 */
Position Food::get_position() const {
    return position_;
}