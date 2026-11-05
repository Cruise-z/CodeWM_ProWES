"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demo and return the resulting game state.

    Returns:
        CaroGame: The game instance after completing the demo moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move horizontal win sequence
    # Moves: (7,0) through (7,8) for player X
    moves = [(7, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")