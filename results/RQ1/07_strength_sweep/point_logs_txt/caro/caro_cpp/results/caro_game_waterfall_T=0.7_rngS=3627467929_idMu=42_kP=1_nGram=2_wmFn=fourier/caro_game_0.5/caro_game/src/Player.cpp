#include "Player.h"
#include <stdexcept>

bool Player::place_mark(int position) {
    // In a real implementation, this would update the game board
    // For now, we'll just validate the position and return true
    if (position < 0 || position > 8) {
        return false;
    }
    // In a more complete implementation, we would actually place the mark
    // on the board, but for this exercise we're focusing on the interface
    return true;
}