"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game
    mechanics.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a horizontal line of 5 X's
    # on the first row (row 0) after the ninth move
    moves = [
        (0, 0),  # X first
        (1, 0),  # O second
        (0, 1),  # X third
        (1, 1),  # O fourth
        (0, 2),  # X fifth
        (1, 2),  # O sixth
        (0, 3),  # X seventh
        (1, 3),  # O eighth
        (0, 4),  # X ninth - completes horizontal line of 5
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")