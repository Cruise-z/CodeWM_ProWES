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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

// Forward declarations to avoid circular dependency
class Rules;

#include <vector>
#include <utility>

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if there is a winner
  // Returns true if there is a winning condition, false otherwise
  bool check_win() const;

  // Place a mark at the specified position for the given player
  // Args:
  //   position: The position on the board where the mark should be placed
  //   player_id: The ID of the player (1 or 2)
  void place_mark(int position, int player_id);

  // Get the current board state
  // Returns a vector representing the board state
  const std::vector<std::pair<int, int>>& get_board_state() const;

 private:
  // Board state represented as a vector of pairs (position, player_id)
  std::vector<std::pair<int, int>> board_state_;
  
  // Maximum number of positions on the board (3x3 grid)
  static constexpr int kMaxPositions = 9;
};

#endif  // INCLUDE_RULES_H_