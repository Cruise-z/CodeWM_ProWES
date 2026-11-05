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
  bool check_win() const;
  
 private:
  // Internal representation of the board state
  // Using a simple array to store positions where marks are placed
  // Assuming a 3x3 board, valid positions are 0-8
  // true = marked, false = unmarked
  bool board_[9] = {false};  // Initialize all positions as unmarked
  
  // Helper method to check win conditions
  bool check_horizontal_win() const;
  bool check_vertical_win() const;
  bool check_diagonal_win() const;
};

#endif  // INCLUDE_RULES_H_