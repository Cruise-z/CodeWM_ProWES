"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo sequence is designed to create a horizontal win for Player X
    on the ninth move. This demonstrates core game mechanics including:
    - Move validation precedence
    - Win condition detection
    - Turn switching
    
    Returns:
        CaroGame: The game instance in its final state after nine moves.
    """
    # Construct a game with default settings
    game: Final[CaroGame] = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    # These positions create five in a row horizontally for Player X
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X first move
        (8, 7),  # O first move
        (7, 8),  # X second move
        (8, 8),  # O second move
        (7, 9),  # X third move
        (8, 9),  # O third move
        (7, 10), # X fourth move
        (8, 10), # O fourth move
        (7, 11)  # X fifth move (winning move)
    ]
    
    # Play each move in the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")