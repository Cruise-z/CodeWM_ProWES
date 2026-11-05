"""
Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This method constructs a CaroGame with the default 15x15 board
    and X as the first player, then executes precisely nine moves
    that result in an X horizontal win on the ninth move.
    
    The game status is printed once upon completion.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()