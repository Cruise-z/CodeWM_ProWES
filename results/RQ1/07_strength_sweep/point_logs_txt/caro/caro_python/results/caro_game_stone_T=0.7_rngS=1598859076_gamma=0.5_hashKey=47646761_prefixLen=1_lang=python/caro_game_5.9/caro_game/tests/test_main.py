"""
Test suite for the Caro game main entry point and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
- Error path coverage for InvalidMoveError and GameOverError
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo correctly executes the canonical sequence and reports X_WON."""
    # Import and test Main.run_demo, expecting it to run successfully
    # We directly invoke run_demo here to check its behavior
    from Main import run_demo
    import sys
    from io import StringIO
    
    # Capture stdout
    old_stdout = sys.stdout
    sys.stdout = captured_output = StringIO()
    
    try:
        run_demo()
        output = captured_output.getvalue().strip()
        
        # Verify the expected single line output
        assert output == "Status: X_WON"
    finally:
        # Restore stdout
        sys.stdout = old_stdout


def test_validation_precedence():
    """
    Test validation precedence rules:
    1. GameOverError raised before any other checks when status != IN_PROGRESS
    2. InvalidMoveError for out-of-bounds or occupied spaces during IN_PROGRESS games
    """
    game = CaroGame()
    
    # Game over: Try moving after game has already ended
    game.move(7, 5)  # X makes a move
    game.move(7, 6)  # O makes a move
    
    # Simulate a win to make the status go to X_WON
    game.move(7, 4)  # X makes another move
    game.move(7, 7)  # O makes another move
    game.move(7, 3)  # X makes another move
    game.move(7, 8)  # O makes another move
    game.move(7, 2)  # X makes another move  
    game.move(7, 9)  # O makes another move
    game.move(7, 1)  # X wins!
    
    # At this point, game status is X_WON
    
    # Validate GameOverError is properly raised when making a move 
    # after game has already ended
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 0)
    
    assert str(excinfo.value) == "Cannot make a move when the game is not in progress"
    
    # Create new fresh game to check InvalidMoveError conditions
    game2 = CaroGame()
    
    # Out-of-bound move in an IN_PROGRESS game - Should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game2.move(15, 5)  # Row 15 is out of range for 15x15 board
        
    assert str(excinfo.value) == "Position is out of board bounds" 
    
    game2.move(7, 5)  # X makes a legal move at (7,5)
    
    # Occupy an already filled spot - Should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game2.move(7, 5)  # Trying to place at already occupied cell
  
    assert str(excinfo.value) == "Position is already occupied"


def test_canonical_nine_move_horizontal_win():
    """
    Verify that canonical nine-move sequence leads to an immediate X win
    on the 9th move as designed.
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 4),  # X places at (7, 4)
        (7, 7),  # O places at (7, 7)
        (7, 3),  # X places at (7, 3)
        (7, 8),  # O places at (7, 8)
        (7, 2),  # X places at (7, 2)
        (7, 9),  # O places at (7, 9)
        (7, 1),  # X places at (7, 1) - creates winning horizontal line
    ]
    
    expected_moves = [
        Move(7, 5, Player.X),  # X places at (7, 5)
        Move(7, 6, Player.O),  # O places at (7, 6)
        Move(7, 4, Player.X),  # X places at (7, 4)
        Move(7, 7, Player.O),  # O places at (7, 7)
        Move(7, 3, Player.X),  # X places at (7, 3)
        Move(7, 8, Player.O),  # O places at (7, 8)
        Move(7, 2, Player.X),  # X places at (7, 2)
        Move(7, 9, Player.O),  # O places at (7, 9)
        Move(7, 1, Player.X),  # X places at (7, 1) - creates winning horizontal line
    ]
    
    previous_history_length = -1
    
    for i, (row, col) in enumerate(moves):
        
        # During first 8 moves, game status must be IN_PROGRESS
        if i < 8:
            assert(game.status() == Status.IN_PROGRESS)
        # On 9th move, game status must be X_WON
        elif i == 8:
            assert(game.status() == Status.IN_PROGRESS)  # Will become WON after move
            
        # Apply the current move
        game.move(row, col)
    
        # History should grow by 1 each time
        assert len(game.history()) == i + 1
         
        # Verify the history matches expected moves
        assert game.history()[i] == expected_moves[i]
    
        # After 9th move, game must be won by X
    assert(game.status() == Status.X_WON)
    
    # Final check that all expected moves occurred
    assert len(game.history()) == 9
    assert(game.winner() == Player.X)


def test_reset_behavior():
    """
    Ensure that a game reset clears history, resets the board, winner, and status
    to initial configuration while keeping initial settings like first player.
    """
    game = CaroGame()
    
    moves = [
        (0, 5),
        (0, 6), 
        (0, 4),
    ]
    
    # Fill up some moves
    for row, col in moves:
        game.move(row, col)
    
    original_status = game.status()
    original_board = game.board()[:]
    original_history = list(game.history())  # Shallow copy
    original_winner = game.winner()
    
    game.reset()  # Perform reset
    
    # After reset, game status must be IN_PROGRESS
    assert(game.status() == Status.IN_PROGRESS)
    
    # Winner should be None for a freshly reset game
    assert(game.winner() is None)
    
    # History should be empty
    assert(len(game.history()) == 0)
    
    # Board should be empty (all None)
    reset_board = game.board()[:]
    for i in range(len(reset_board)):
        for j in range(len(reset_board[i])):
           assert resset_board[i][j] is None
            
    # Current player should be the same as the starting (first) player
    assert(game.current_player() == game._first_player)
    
    # Size of board should be preserved
    assert(len(reset_board) == 15)