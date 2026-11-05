"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The canonical sequence is designed to produce a horizontal win for X
    on the ninth move. This demonstrates core game mechanics including:
    - Validation precedence
    - Turn handling
    - Win condition detection
    - Game state transition

    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence
    # These positions create a horizontal win for X on the 9th move
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X plays in center
        (7, 6),  # Move 2: O plays left of X
        (7, 8),  # Move 3: X plays right of center
        (7, 5),  # Move 4: O plays further left
        (7, 9),  # Move 5: X plays further right
        (7, 4),  # Move 6: O plays further left
        (7, 10), # Move 7: X plays further right
        (7, 3),  # Move 8: O plays further left
        (7, 11)  # Move 9: X plays further right to win
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single output line
    print(f"Status: {final_game.status().value}")