#ifndef PLAYER_H
#define PLAYER_H

#include <vector>

class Player {
public:
    /**
     * Places a mark on the board at the specified position.
     * @param position The position (0-8) where the mark should be placed.
     * @return True if the move was valid and placed, false otherwise.
     */
    bool place_mark(int position);
    
    /**
     * Gets the player's mark value.
     * @return The mark value (1 for X, 2 for O).
     */
    int get_mark() const;
    
    /**
     * Sets the player's mark value.
     * @param mark The mark value to set (1 for X, 2 for O).
     */
    void set_mark(int mark);
    
private:
    int mark_;  ///< The player's mark (1 for X, 2 for O)
};

#endif // PLAYER_H