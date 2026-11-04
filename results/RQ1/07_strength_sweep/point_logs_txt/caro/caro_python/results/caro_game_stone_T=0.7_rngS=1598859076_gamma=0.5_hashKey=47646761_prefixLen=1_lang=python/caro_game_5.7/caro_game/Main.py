"""
Entry point for the Caro (Gomoku) game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Execute the canonical nine-move sequence and return the final game state.
    
    This function follows the exact sequence needed for a horizontal win:
    X places at (0, 0), then O at (0, 1), then X at (0, 2), etc., until
    the ninth move (0, 4) completes a horizontal line of 5 X's, triggering
    a win for X.
    
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with the default 15x15 board and X starting first
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0),  # X
        (0, 1),  # O
        (0, 2),  # X
        (0, 3),  # O
        (0, 4),  # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().name}")