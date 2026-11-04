#ifndef PLAYER_H
#define PLAYER_H

#include <vector>
#include <array>

class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark on the board at the specified position
    // Returns true if the move was valid, false otherwise
    bool place_mark(int row, int col, std::array<std::array<int, 3>, 3>& board);
};

#endif // PLAYER_H