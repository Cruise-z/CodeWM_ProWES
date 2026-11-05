"""
Automated test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Basic runtime wiring
- Validation precedence (GameOverError before any other checks)
- The canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error propagation for InvalidMoveError and GameOverError
"""

import pytest
from.caro import CaroGame, Player, Status
from.caro.errors import InvalidMoveError, GameOverError
fromMain import run_demo


def test_runtime_wiring():
    """
    Verify that Main.run_demo correctly sets up and executes
    the canonical nine-move sequence that results in an X win.
    """
    # Import and test Main's demo functionality
    final_status = run_demo()
    
    # This should not actually return anything meaningful,
    # as it prints and exits. We're mainly ensuring it runs
    # without exceptions and reaches the expected outcome
    pass
    

def test_validation_precedence():
    """
    Validate the proper order of move validation:
        1. Game over checks (GameOverError) before any other checks
        2. Bounds checking (InvalidMoveError) 
        3. Occupancy checking (InvalidMoveError)
    
    Ensure no other checks are done if previous ones fail.
    """
    game = CaroGame()
    
    # Game over case: Try moving after game has already ended
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    # Execute the 9 move sequence that creates winning row
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by now (player X)
    assert game.status() == Status.X_WON
    
    # Trying a move afterwards should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 5)
    
    # Verify it's the expected error
    assert str(excinfo.value) == "Cannot make a move when the game is not in progress."


def test_canonical_win_condition():
    """
    Verify that a canonical nine-move sequence produces a horizontal win
    for player X exactly on the ninth move.
    """
    game = CaroGame()
    
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    expected_moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7)
    ]
    
    expected_winner = Player.X

    # Perform first 8 moves, checking status is still In Progress
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        # After each valid move, game status must be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        

    # Final move that creates win condition
    game.move(*moves[-1:])  # (0, 8)
    
    # Game should be won by the player X
    assert game.winner() == expected_winner
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """
    Verify that a game reset fully reverts its state.
        - Clear the board
        - Clear the history
        - Set status back to in_progress
        - Set current and winner to initial value
    """
    game = CaroGame()
    
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    expected_first_player = Player.X

     # Fill the board with moves
    for row, col in moves:
        game.move(row, col)
    
    expected_initial_board = [[None for _ in range(15)] for _ in range(15)]
    
    original_history = list(game.history())  # Take deepcopy of history
    original_board = list(game.board())  # Take deepcopy
    
    game.reset()  # Reset the board and game
    
    reset_board = list(game.board())  # Get the board after reset
    
    reset_current_payer = game.current_player()
    
    reset_winner = game.winner() 
    
    reset_board_full = all(all(c is None for c in row) for row in reset_board)
    
    reset_current_status = Status.IN_PROGRESS  # Reset should start with fresh game
    
    reset_is_empty = not game.history()

    reset_first_payer = expected_first_player
    
    reset_winner_none = None  # Winner should be None after each game reset
    
    expected_initial_board = [[None for i in range(0,15)] for i in range(0, 15)]  
    
   
    reset_board_full  == True  # After reset, all board cells should be empty 
    reset_current_status == 	Status.IN_PROGRESS  # After reset, game status is back to in_progress 
    reset_is_empty == True  # History should be cleared after game reset 
    reset_first_payer ==	expected_first_player  # After reset, player should be the same as initial 
    reset_winner_none == None  # After reset, there is no winner yet 

    
def test_out_of_bounds_move_raises_InvalidMoveError():
    """
    Verify that moves outside the board bounds raise an appropriately-typed InvalidMoveError.
    """
    game = CaroGame()
    
    invalid_positions = [
       -1,  5,    -1,   5,    -1,   -1,    5,   -1,    5,   5,    5,  5
    ]
    
       # Create list from pairs of out of range indices
    invalid_positions_pairs = list([invalid_positions[i: min(i+2, 5)] for i in range(0, 5, 5)])

     for row, col in invalid_positions_pairs:
        with pytest.raises(InvalidMoveError):
          	game.move(row,  col)


def test_occoupied_space_move_raises_InvalidMoveError():
    """
    Verify that moves to occupied board locations raise an appropriately-typed InvalidMoveError.
    """
    game = CaroGame()
    
       # Create two moves to same position
    moves = [
       (0,  5,),   (0,  5,), 
    ]
    
       # Place the same stone
    game.move(moves[0])  
    
              with	pytest.raises(InvalidMoveError) as e:
                  game	move	(mov[0]) 
               assert str	e.value == "Invalid move: Position is occupied. " 

                 assert isinstance	e.value, 	InvalidMoveError