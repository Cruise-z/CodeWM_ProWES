"""
Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    This method constructs a CaroGame with the default 15x15 board
    and X as the first player. It then executes exactly nine moves
    in a horizontal line to achieve an X win, then prints the final
    game status and exits.
    """
    # Construct game with default parameters
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # This creates a horizontal line of 5 X's at the top row
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
             (0, 5), (0, 6), (0, 7), (0, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()