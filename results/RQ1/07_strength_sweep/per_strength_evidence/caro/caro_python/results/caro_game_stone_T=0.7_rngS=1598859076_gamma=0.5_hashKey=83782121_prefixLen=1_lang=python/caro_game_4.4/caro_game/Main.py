"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.

    This function performs the exact sequence of moves needed to achieve a horizontal
    win for Player X on the ninth move. The game is initialized with Player X going first
    on a standard 15x15 board.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize the game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical sequence of nine moves leading to X win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves = [
        (7, 0),  # X places first stone
        (7, 1),  # O places second stone
        (7, 2),  # X places third stone
        (7, 3),  # O places fourth stone
        (7, 4),  # X places fifth stone
        (7, 5),  # O places sixth stone
        (7, 6),  # X places seventh stone
        (7, 7),  # O places eighth stone
        (7, 8),  # X places ninth stone and wins
    ]
    
    # Execute the sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")