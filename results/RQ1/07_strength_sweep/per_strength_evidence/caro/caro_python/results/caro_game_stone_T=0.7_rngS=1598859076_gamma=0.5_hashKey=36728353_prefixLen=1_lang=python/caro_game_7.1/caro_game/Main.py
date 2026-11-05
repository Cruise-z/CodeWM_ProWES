"""Demonstration of the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the first player,
then performs the exactly nine canonical moves to result in an X win,
printing the status once and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the resulting game state.

    Executes the precise move sequence to trigger a horizontal win for X:
    1. X at (7, 3)
    2. O at (7, 4)
    3. X at (7, 5)
    4. O at (7, 6)
    5. X at (7, 7)
    6. O at (7, 8)
    7. X at (7, 9)
    8. O at (7, 10)
    9. X at (7, 11) - completes horizontal win

    Returns:
        CaroGame with the final state after the nine moves.
    """
    # Construct game with defaults: 15x15 board, first player X
    game = CaroGame()
    
    # Execute canonical nine-move sequence
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10),
        (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final result
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")