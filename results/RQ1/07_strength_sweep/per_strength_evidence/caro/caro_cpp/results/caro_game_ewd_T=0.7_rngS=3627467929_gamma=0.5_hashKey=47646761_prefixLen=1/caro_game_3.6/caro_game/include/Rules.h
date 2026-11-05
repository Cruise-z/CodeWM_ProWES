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

class Rules {
 public:
  // Constructor
  Rules();

  // Destructor
  ~Rules();

  // Check if there is a winner
  // Returns true if there is a winning condition, false otherwise
  bool check_win() const;
  
 private:
  // Internal representation of the board state
  // Using a simple array to track which positions have been marked
  // Index 0-8 represent the 9 positions on the board
  // Value true means the position is marked, false means unmarked
  bool board_state_[9] = {false};  // Initialize all positions as unmarked
  
  // Helper function to check if a player has won
  // This function assumes that both players have made moves
  // Returns true if there is a winning line, false otherwise
  bool check_winner() const;
};

#endif  // INCLUDE_RULES_H_