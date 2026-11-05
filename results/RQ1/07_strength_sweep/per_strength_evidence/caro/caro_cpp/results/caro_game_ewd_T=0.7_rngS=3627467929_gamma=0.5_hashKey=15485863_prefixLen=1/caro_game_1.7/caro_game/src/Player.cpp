#include "Player.h"

// Place a mark at the specified position
// Position should be between 0 and 8 (inclusive)
// Returns true if the move was valid, false otherwise
bool Player::place_mark(int position) {
    // In a full implementation, this would place a mark on the board
    // For now, we'll just validate the position range
    if (position >= 0 && position <= 8) {
        return true;
    }
    return false;
}