"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo sequence is designed to create a horizontal win for Player X
    on the ninth move. This demonstrates core game mechanics including:
    - Move validation precedence
    - Win condition detection
    - Game state transition
    
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Construct a game with default 15x15 size and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates assume a 15x15 board with zero-based indexing
    sequence: Final[list[tuple[int, int]]] = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Execute each move in the sequence
    for row, col in sequence:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")