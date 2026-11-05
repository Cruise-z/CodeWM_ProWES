"""Demonstration of the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the first player,
then performs the exactly nine canonical moves to result in an X win,
printing the status once and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo sequence.

    Executes the sequence of moves leading to an X win on the ninth move,
    then returns the resulting game instance.

    Returns:
        CaroGame with the demo moves executed.
    """
    # Create the Caro game with a 15x15 board and X as the starting player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the nine canonical moves
    moves = [
        (7, 7),  # Center of the board
        (7, 8),
        (7, 6),
        (7, 9),  # Horizontal win on 9th move
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and print final result
    result = run_demo()
    print(f"Status: {result.status().value}")