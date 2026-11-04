#include "Player.h"
#include <vector>

// Static member initialization
std::vector<int> Player::board_state = std::vector<int>(9, 0);

void Player::place_mark(int position) {
    // Validate position
    if (position < 0 || position > 8) {
        return;
    }
    
    // Place mark on the board (1 for player 1, 2 for player 2)
    // This is a simplified implementation - in a real game,
    // the player ID would be tracked separately
    if (board_state[position] == 0) {
        board_state[position] = 1; // Simplified: always place player 1's mark
    }
}