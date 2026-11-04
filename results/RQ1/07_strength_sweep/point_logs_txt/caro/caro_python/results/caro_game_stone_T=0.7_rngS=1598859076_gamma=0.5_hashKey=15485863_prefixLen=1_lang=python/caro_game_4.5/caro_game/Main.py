"""Entry point for the Caro game demo.

This script demonstrates the canonical nine-move sequence that leads to
an X win, printing the final status once and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.

    Returns:
        The final CaroGame instance after completing the sequence.
    """
    # Create a new game with the default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine moves that result in an X win
    # These are hardcoded coordinates for a horizontal win scenario
    moves = [
        (7, 6), (8, 6), (7, 7), (8, 7), (7, 8), 
        (8, 8), (7, 9), (8, 9), (7, 10)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status and return the game object
    print(f"Status: {game.status().value}")
    return game


if __name__ == "__main__":
    run_demo()