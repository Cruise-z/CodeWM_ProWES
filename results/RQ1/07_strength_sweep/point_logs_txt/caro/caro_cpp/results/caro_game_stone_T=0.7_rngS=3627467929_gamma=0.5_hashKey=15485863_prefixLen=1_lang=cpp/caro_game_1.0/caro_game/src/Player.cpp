#include "Player.h"
#include <vector>

class Player {
private:
    std::vector<bool> board_positions;  // Tracks which positions are marked

public:
    Player() : board_positions(9, false) {}  // Initialize 9 positions as unmarked
    
    // Place a mark at the specified position
    void place_mark(int position) {
        if (position >= 0 && position < 9) {
            board_positions[position] = true;
        }
    }
};