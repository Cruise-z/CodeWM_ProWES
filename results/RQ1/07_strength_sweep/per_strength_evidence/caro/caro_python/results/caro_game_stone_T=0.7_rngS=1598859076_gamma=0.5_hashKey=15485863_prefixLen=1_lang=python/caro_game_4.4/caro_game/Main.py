"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The canonical sequence is designed to produce a horizontal win for X
    on the ninth move. This demonstrates core game mechanics including:
    - Turn alternation
    - Win condition detection
    - Game state transition

    Returns:
        The game object in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates assume a 15x15 board with 0-based indexing
    # The sequence creates a horizontal line of 5 X's at row 7, columns 0-4
    # then continues to complete the line at positions 5-6 (9 moves total)
    canonical_moves: Final[list[tuple[int, int]]] = [
        (7, 0),  # X's move
        (8, 0),  # O's move
        (7, 1),  # X's move
        (8, 1),  # O's move
        (7, 2),  # X's move
        (8, 2),  # O's move
        (7, 3),  # X's move
        (8, 3),  # O's move
        (7, 4),  # X's move (winning move)
    ]
    
    # Execute each move in the canonical sequence
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Print the final status once and exit
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()