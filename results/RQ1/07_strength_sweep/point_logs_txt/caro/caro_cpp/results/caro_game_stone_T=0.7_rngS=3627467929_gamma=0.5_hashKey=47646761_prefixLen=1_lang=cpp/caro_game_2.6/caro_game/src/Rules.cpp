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

#include "Rules.h"
#include <algorithm>
#include <stdexcept>

// Define the static member
const std::vector<std::vector<std::int32_t>> Rules::kWinningLines = {
    {0, 1, 2},  // Top row
    {3, 4, 5},  // Middle row
    {6, 7, 8},  // Bottom row
    {0, 3, 6},  // Left column
    {1, 4, 7},  // Middle column
    {2, 5, 8},  // Right column
    {0, 4, 8},  // Diagonal from top-left to bottom-right
    {2, 4, 6}   // Diagonal from top-right to bottom-left
};

Rules::Rules() {
  // Initialize the board state with zeros (empty cells)
  board_state_.resize(9, 0);
}

Rules::~Rules() = default;

bool Rules::check_win() const {
  // Check for each player (1 and 2)
  for (std::int32_t player_id = 1; player_id <= 2; ++player_id) {
    if (check_line_win(player_id)) {
      return true;
    }
  }
  return false;
}

bool Rules::check_draw() const {
  // Check if all cells are filled (no empty cells)
  return std::none_of(board_state_.begin(), board_state_.end(),
                      [](std::int32_t cell) { return cell == 0; });
}

bool Rules::update_board(std::int32_t position, std::int32_t player_id) {
  // Validate the position
  if (!is_valid_position(position)) {
    return false;
  }
  
  // Validate the player_id
  if (player_id != 1 && player_id != 2) {
    return false;
  }
  
  // Update the board state
  board_state_[position] = player_id;
  return true;
}

const std::vector<std::int32_t>& Rules::get_board_state() const {
  return board_state_;
}

bool Rules::is_valid_position(std::int32_t position) const {
  // Check if position is within valid range [0, 8]
  if (position < 0 || position > 8) {
    return false;
  }
  
  // Check if the cell is already occupied
  return board_state_[position] == 0;
}

bool Rules::check_line_win(std::int32_t player_id) const {
  // Iterate through each winning line
  for (const auto& line : kWinningLines) {
    // Check if all positions in this line belong to the player
    bool line_complete = true;
    for (std::int32_t pos : line) {
      if (board_state_[pos] != player_id) {
        line_complete = false;
        break;
      }
    }
    
    if (line_complete) {
      return true;
    }
  }
  
  return false;
}