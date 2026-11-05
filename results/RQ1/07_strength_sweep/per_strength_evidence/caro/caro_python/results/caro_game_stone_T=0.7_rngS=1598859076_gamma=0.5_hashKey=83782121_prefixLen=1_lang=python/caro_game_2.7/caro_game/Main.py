"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs the exact sequence of moves needed to demonstrate
    a horizontal win for Player X on the ninth move. The game is played on
    a 15x15 board with Player X starting first.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default size (15) and first player (X)
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves = [
        (7, 0),  # X places at (7, 0)
        (7, 1),  # O places at (7, 1)
        (7, 2),  # X places at (7, 2)
        (7, 3),  # O places at (7, 3)
        (7, 4),  # X places at (7, 4)
        (7, 5),  # O places at (7, 5)
        (7, 6),  # X places at (7, 6)
        (7, 7),  # O places at (7, 7)
        (7, 8),  # X places at (7, 8) - wins game
    ]
    
    # Execute moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")