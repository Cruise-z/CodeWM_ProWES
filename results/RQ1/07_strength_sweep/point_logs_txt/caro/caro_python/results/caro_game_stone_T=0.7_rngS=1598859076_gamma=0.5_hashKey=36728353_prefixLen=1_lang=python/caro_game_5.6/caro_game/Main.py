"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo and print final result."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move sequence:
    # 1. X at (7, 5)
    # 2. O at (7, 6)
    # 3. X at (7, 7)
    # 4. O at (7, 8)
    # 5. X at (7, 9)
    # 6. O at (7, 4)
    # 7. X at (7, 3)
    # 8. O at (7, 2)
    # 9. X at (7, 1) - completes horizontal win for X
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 4), (7, 3), (7, 2), (7, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()