"""
Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    This function follows the exact sequence:
    1. Create a CaroGame with default 15x15 board and X as first player
    2. Execute exactly 9 moves in a horizontal line
    3. Print the final status (should be X_WON)
    
    Returns:
        tuple: (final_game_state, winner_player)
               final_game_state is the status of the game after 9 moves
               winner_player is the player who won (or None if draw)
    """
    # Create new game with default parameters
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # This creates a horizontal line of X pieces that ends with the 9th move
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # 5 moves
        (7, 4), (7, 3), (7, 2), (7, 1)           # 4 moves
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Get final result
    final_status = game.status()
    final_winner = game.winner()
    
    print(f"Status: {final_status.value}")
    
    return (final_status, final_winner)


if __name__ == "__main__":
    run_demo()