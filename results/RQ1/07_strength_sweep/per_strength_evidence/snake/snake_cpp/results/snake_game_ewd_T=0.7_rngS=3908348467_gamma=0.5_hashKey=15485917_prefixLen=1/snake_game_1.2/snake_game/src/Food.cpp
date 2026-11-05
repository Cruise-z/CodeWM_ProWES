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
 * Initializes the food as not generated.
 */
Food::Food() : position_({0, 0}), is_generated_(false) {
}

/**
 * @brief Generates food at the specified position.
 * 
 * Sets the food's position and marks it as generated.
 * 
 * @param x The x-coordinate where the food should be generated
 * @param y The y-coordinate where the food should be generated
 */
void Food::Generate(int x, int y) {
    position_ = {x, y};
    is_generated_ = true;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed (not generated).
 */
void Food::Consume() {
    is_generated_ = false;
}

/**
 * @brief Checks if the food has been generated.
 * 
 * @return true if the food is currently generated, false otherwise
 */
bool Food::IsGenerated() const {
    return is_generated_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A pair representing the (x, y) coordinates of the food
 */
std::pair<int, int> Food::GetPosition() const {
    return position_;
}