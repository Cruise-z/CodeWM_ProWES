"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are completed.

    Returns:
        The final state of the CaroGame after the canonical sequence.
    """
    # Construct a new game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Define the canonical nine-move sequence that results in a horizontal X win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves: List[tuple[int, int]] = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - This move completes a horizontal line of 5 and wins the game
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game


if __name__ == "__main__":
    # Run the demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")