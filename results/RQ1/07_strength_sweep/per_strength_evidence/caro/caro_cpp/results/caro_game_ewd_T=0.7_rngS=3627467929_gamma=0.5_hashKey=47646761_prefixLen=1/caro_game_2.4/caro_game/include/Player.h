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

#ifndef INCLUDE_PLAYER_H_
#define INCLUDE_PLAYER_H_

class Player {
 public:
  // Default constructor
  Player();

  // Destructor
  ~Player();

  // Place a mark at the specified position
  // @param position The position where the mark should be placed
  void place_mark(int position);
  
 private:
  // Internal representation of the player's marks
  // Using a simple array to store positions, assuming maximum 9 positions for a 3x3 board
  static const int kMaxPositions = 9;
  int marks_[kMaxPositions];
  int mark_count_;
};

#endif  // INCLUDE_PLAYER_H_