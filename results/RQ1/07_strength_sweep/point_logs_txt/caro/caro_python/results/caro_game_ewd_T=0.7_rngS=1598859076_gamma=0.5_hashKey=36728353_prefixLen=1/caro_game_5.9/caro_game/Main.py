"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
for Player X, printing the final game status once.
"""

from caro import CaroGame, Player

def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence:
    # Moves 1-8: Player X places marks horizontally to set up win
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - completes horizontal win
    ]

    for row, col in moves:
        game.move(row, col)
    
    # Print final state
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()