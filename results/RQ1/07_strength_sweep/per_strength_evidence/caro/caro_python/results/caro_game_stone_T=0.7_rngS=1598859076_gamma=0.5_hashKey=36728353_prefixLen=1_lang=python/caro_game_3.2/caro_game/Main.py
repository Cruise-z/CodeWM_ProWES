"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo and print final status."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence
    # Moves: (0, 0) through (0, 8) to form a horizontal win for X
    moves = [(0, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()