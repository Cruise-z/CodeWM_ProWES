#ifndef PLAYER_H
#define PLAYER_H

#include <vector>

class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark on the board at the specified position
    // Returns true if the move was valid, false otherwise
    bool place_mark(std::vector<int>& board, int position, int player_id);
};

#endif // PLAYER_H