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
 * @param position The initial position of the food.
 */
Food::Food(const std::vector<int>& position)
    : position_(position),
      consumed_(false) {
}

/**
 * @brief Generates new food at the specified position.
 * 
 * @param position The position where the food should be generated.
 */
void Food::Generate(const std::vector<int>& position) {
    position_ = position;
    consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated at a new position.
 */
void Food::Consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A vector containing the x and y coordinates of the food.
 */
const std::vector<int>& Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return true if the food is consumed, false otherwise.
 */
bool Food::IsConsumed() const {
    return consumed_;
}