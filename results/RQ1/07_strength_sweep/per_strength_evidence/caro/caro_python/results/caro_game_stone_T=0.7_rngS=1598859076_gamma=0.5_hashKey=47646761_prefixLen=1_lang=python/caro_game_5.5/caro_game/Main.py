"""
Entry point for the Caro (Gomoku) game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from caro import CaroGame, Player, Status


def run_demo():
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function demonstrates the expected behavior of the CaroGame
    by playing exactly nine moves that result in a horizontal win for X,
    then prints the final game status.
    """
    # Create a new game with the default 15x15 board and X starting
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Moves are chosen such that they form a horizontal line of 5 stones for X
    moves = [
        (7, 6), (7, 5), (7, 7), (7, 4),
        (7, 8), (7, 3), (7, 9), (7, 2),
        (7, 10)  # This move completes the five-in-a-row for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()