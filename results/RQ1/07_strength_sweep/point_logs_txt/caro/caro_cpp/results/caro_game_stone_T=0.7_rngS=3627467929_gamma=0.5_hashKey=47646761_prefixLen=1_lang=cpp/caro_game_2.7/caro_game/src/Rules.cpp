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
#include <array>

Rules::Rules() : board_state_(9, 0) {}

Rules::~Rules() = default;

bool Rules::check_win() const {
  return check_winner();
}

bool Rules::check_draw() const {
  return check_for_draw();
}

void Rules::update_board(std::int32_t position, std::int32_t player_id) {
  // Validate position is within valid range [0, 8]
  if (position >= 0 && position <= 8 && player_id >= 1 && player_id <= 2) {
    board_state_[position] = player_id;
  }
}

const std::vector<std::int32_t>& Rules::get_board_state() const {
  return board_state_;
}

bool Rules::check_winner() const {
  // Define winning combinations (rows, columns, diagonals)
  const std::array<std::array<int, 3>, 8> winning_combinations = {{
      {{0, 1, 2}},  // Top row
      {{3, 4, 5}},  // Middle row
      {{6, 7, 8}},  // Bottom row
      {{0, 3, 6}},  // Left column
      {{1, 4, 7}},  // Middle column
      {{2, 5, 8}},  // Right column
      {{0, 4, 8}},  // Diagonal
      {{2, 4, 6}}   // Anti-diagonal
  }};
  
  // Check each winning combination
  for (const auto& combo : winning_combinations) {
    // All three positions must be the same and non-empty
    if (board_state_[combo[0]] != 0 &&
        board_state_[combo[0]] == board_state_[combo[1]] &&
        board_state_[combo[1]] == board_state_[combo[2]]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_for_draw() const {
  // Check if board is full (no zeros left)
  return std::none_of(board_state_.begin(), board_state_.end(),
                      [](std::int32_t cell) { return cell == 0; });
}