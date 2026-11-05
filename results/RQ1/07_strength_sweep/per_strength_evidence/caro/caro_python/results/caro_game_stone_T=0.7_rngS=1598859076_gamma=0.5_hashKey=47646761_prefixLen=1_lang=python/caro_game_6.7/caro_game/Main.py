"""
Entry point for the Caro (Gomoku) game demonstration.

This script executes the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """
    Execute the canonical nine-move demo sequence.

    This function follows the exact sequence needed to achieve a
    horizontal win for player X on the ninth move, as defined by
    the requirements.

    Returns:
        A CaroGame instance in the final X_WON state after nine moves.
    """
    # Create a new game with the default 15x15 board and X as the first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X move
        (7, 6),  # O move
        (7, 4),  # X move
        (7, 7),  # O move
        (7, 3),  # X move
        (7, 8),  # O move
        (7, 2),  # X move
        (7, 9),  # O move
        (7, 1),  # X move (should result in a horizontal win)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().name}")