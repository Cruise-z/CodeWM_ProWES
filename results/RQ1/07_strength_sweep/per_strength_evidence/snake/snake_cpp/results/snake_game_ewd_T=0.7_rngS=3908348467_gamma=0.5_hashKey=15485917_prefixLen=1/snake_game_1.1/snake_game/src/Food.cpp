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
 * Initializes the food as inactive (not generated).
 */
Food::Food() : active_(false) {}

/**
 * @brief Generates food at the specified position.
 * 
 * @param position The position where the food should be generated
 */
void Food::generate(const Position& position) {
    position_ = position;
    active_ = true;
}

/**
 * @brief Consumes the food, making it inactive.
 * 
 * This method should be called when the snake eats the food.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Checks if the food is currently active (generated and not consumed).
 * 
 * @return true if the food is active, false otherwise
 */
bool Food::is_active() const {
    return active_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food, or an invalid position if not active
 */
Position Food::get_position() const {
    return position_;
}