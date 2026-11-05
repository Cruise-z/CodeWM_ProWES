"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game state is returned after all moves are made.

    Returns:
        The final CaroGame instance after executing the canonical sequence.
    """
    # Construct game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to X win
    # Positions chosen to create a horizontal line of 5 X's
    moves: List[tuple[int, int]] = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - last move completes 5 in a row horizontally
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")