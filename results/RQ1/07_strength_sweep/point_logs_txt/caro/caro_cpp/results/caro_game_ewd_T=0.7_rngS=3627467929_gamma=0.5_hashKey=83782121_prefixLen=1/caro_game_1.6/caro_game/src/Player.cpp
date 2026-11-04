#include "Player.h"
#include <vector>
#include <algorithm>

class ConcretePlayer : public Player {
private:
    std::vector<bool> board_state;
    
public:
    ConcretePlayer() : board_state(9, false) {}
    
    bool place_mark(int position) override {
        // Validate position
        if (position < 0 || position >= 9) {
            return false;
        }
        
        // Check if position is already taken
        if (board_state[position]) {
            return false;
        }
        
        // Place the mark
        board_state[position] = true;
        return true;
    }
};