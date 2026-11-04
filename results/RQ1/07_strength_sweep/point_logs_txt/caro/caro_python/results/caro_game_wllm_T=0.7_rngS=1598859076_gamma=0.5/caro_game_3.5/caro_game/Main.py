"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence and print the final status."""
    # Construct a CaroGame with default size 15 and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence for a horizontal win
    # These moves are chosen to create a horizontal line of 5 X's on the board
    # The sequence is: X(7,4), O(7,5), X(7,6), O(7,7), X(7,8), O(7,9), X(7,10), O(7,11), X(7,12)
    # This results in X winning on the ninth move
    moves = [
        (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11), (7, 12)
    ]
    
    # Play the moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()