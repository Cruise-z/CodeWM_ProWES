#include "Player.h"
#include <stdexcept>

// Concrete implementation of Player for Tic Tac Toe
class TicTacToePlayer : public Player {
private:
    // Player ID: 1 for player1, 2 for player2
    int player_id_;
    
public:
    explicit TicTacToePlayer(int player_id) : player_id_(player_id) {
        if (player_id_ != 1 && player_id_ != 2) {
            throw std::invalid_argument("Player ID must be 1 or 2");
        }
    }
    
    void place_mark(int position) override {
        // In a real implementation, this would place a mark on the board
        // For now, we just validate the position
        if (position < 0 || position > 8) {
            throw std::out_of_range("Position must be between 0 and 8");
        }
        // In a full implementation, this would update the board state
        // For now, we're just validating the input
    }
};

// Factory function to create players
std::unique_ptr<Player> create_player(int player_id) {
    return std::make_unique<TicTacToePlayer>(player_id);
}