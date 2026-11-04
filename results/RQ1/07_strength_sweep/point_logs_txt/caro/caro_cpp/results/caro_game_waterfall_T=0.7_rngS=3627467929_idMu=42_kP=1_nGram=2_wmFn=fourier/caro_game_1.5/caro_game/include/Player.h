#ifndef PLAYER_H
#define PLAYER_H

#include <vector>

class Player {
public:
    Player() = default;
    ~Player() = default;
    
    /**
     * Place a mark on the board at the specified position
     * @param position The position (0-8) where the mark should be placed
     * @return True if the move was valid, false otherwise
     */
    bool place_mark(std::vector<int>& board, int position);
};

#endif // PLAYER_H