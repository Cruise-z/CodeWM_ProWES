"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the resulting game state."""
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move sequence to achieve a horizontal win for X
    # These moves form a horizontal line for X at row 7 (center of 15x15 board)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10),
        (7, 11),  # This move completes the five-in-a-row for X
    ]
    
    for row, col in moves[:-1]:  # Execute first 8 moves
        game.move(row, col)
    
    # Execute final move to trigger win condition for X
    game.move(moves[-1][0], moves[-1][1])
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")