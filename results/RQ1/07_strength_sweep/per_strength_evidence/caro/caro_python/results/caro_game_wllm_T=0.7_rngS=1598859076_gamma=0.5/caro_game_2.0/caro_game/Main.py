"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player X on the ninth move.
    The board is 15x15 with Player X starting first.
    
    Returns:
        CaroGame: The game state after executing all nine moves.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These are fixed coordinates that create a horizontal line of 5 for X
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), 
        (6, 6), (7, 7), (6, 7), (7, 8)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")