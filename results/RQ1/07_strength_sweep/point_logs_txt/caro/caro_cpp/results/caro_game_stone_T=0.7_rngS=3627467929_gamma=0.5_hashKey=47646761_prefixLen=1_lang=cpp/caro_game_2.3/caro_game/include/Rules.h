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
#include <array>

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if there is a winner
  // @return: true if there is a winner, false otherwise
  bool check_win() const;

  // Place a mark at the specified position
  // @param position: The position where the mark should be placed (0-8)
  // @param player_id: The ID of the player placing the mark (1 or 2)
  void place_mark(int position, int player_id);

  // Get the current board state
  // @return: An array representing the current board state
  const std::array<int, 9>& get_board_state() const;

 private:
  // Board state represented as an array of 9 integers
  // 0 = empty, 1 = player 1 mark, 2 = player 2 mark
  std::array<int, 9> board_state_;

  // Helper function to check for winning conditions
  bool check_winner(int player_id) const;
};

#endif  // INCLUDE_RULES_H_