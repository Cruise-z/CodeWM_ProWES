"""Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError on out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the board has the expected moves
    board = game.board()
    
    # Verify the board is 15x15
    assert len(board) == 15
    assert len(board[0]) == 15
    
    # Verify the final move sequence (should be 9 moves)
    assert len(game.history()) == 9
    
    # Verify X has won
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should result in a completed game
    
    # Attempting to make a move after game completion should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Out-of-bounds coordinates should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make a valid move
    game.move(7, 7)
    
    # Trying to make another move at the same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence specifically."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence of moves that results in X win
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6), 
        (7, 2), (7, 3), (7, 4), (7, 7), 
        (7, 8)
    ]
    
    # Execute first 8 moves - no win should occur
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Current player should be X (since X started and O played last)
        assert game.current_player() == Player.X
        
        # Verify the board has the expected moves so far
        board = game.board()
        if i % 2 == 0:  # X move
            assert board[row][col] == Player.X
        else:  # O move
            assert board[row][col] == Player.O
    
    # Execute the 9th move - X should win
    game.move(7, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain 9 moves
    assert len(game.history()) == 9
    
    # Final board should have X in the win position
    board = game.board()
    assert board[7][8] == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board = game.board()
    for row in range(15):
        for col in range(15):
            assert board[row][col] is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # Game should be ready for new moves
    game.move(0, 0)
    assert game.board()[0][0] == Player.X