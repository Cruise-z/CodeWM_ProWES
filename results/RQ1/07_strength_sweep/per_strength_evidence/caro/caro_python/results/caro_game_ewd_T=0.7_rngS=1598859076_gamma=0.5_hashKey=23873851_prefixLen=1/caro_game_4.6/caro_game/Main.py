"""Entry point for the Caro game demonstration.

Executes the canonical nine-move horizontal win sequence and prints the final game state.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # Position: (7, 0) to (7, 8) for player X
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and print final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")