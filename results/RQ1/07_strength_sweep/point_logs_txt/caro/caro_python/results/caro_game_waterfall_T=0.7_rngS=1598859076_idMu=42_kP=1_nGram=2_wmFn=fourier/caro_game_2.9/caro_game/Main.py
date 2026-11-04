"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence places X in a horizontal line to achieve victory on the 9th move.
    This function performs exactly nine moves: X at (7,0) through (7,4), then O at (7,5),
    followed by X at (7,6) through (7,8). The game ends with X winning.
    
    Returns:
        The final CaroGame state after executing the canonical sequence.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence:
    # X places stones horizontally at positions (7,0) through (7,4) 
    moves_x = [(7, i) for i in range(5)]
    # O places at (7,5)  
    moves_o = [(7, 5)]
    # X continues at (7,6) through (7,8)
    moves_x2 = [(7, i) for i in range(6, 9)]

    # Execute all moves
    for row, col in moves_x:
        game.move(row, col)
        
    for row, col in moves_o:
        game.move(row, col)
        
    for row, col in moves_x2:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")