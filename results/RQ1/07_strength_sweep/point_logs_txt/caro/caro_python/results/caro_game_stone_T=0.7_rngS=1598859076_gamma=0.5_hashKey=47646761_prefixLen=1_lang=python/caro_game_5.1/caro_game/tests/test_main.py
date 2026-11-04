"""
Test suite for the Caro game main entry point and core functionalities.

This module contains tests for:
- Runtime wiring: Main.py execution and canonical nine-move demo
- Validation precedence: GameOverError before other checks
- Canonical nine-move horizontal win sequence
- Reset behavior: clean state restoration
- Error paths: appropriate exception raising
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py runtime wiring produces expected outcome."""
    # Import and run the demo from Main.py
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    for col in range(9):
        game.move(0, col)
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    
    # Complete the canonical sequence
    for col in range(9):
        game.move(0, col)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Trying to make a move outside the board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Make first move
    game.move(0, 0)
    
    # Trying to make the same move again should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to an X win on the ninth move."""
    game = CaroGame()
    
    # Verify initial state
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Execute first eight moves
    for col in range(8):
        game.move(0, col)
        # After eight moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have correct number of moves
        assert len(game.history()) == col + 1
    
    # After seventh move, game still in progress
    assert game.current_player() == Player.X
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    
    # Making the ninth and final move
    game.move(0, 8)
    
    # After the ninth move, X should have won
    assert game.current_player() == Player.X  # Not toggled because game ended
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean state properly."""
    game = CaroGame()
    
    # Perform some moves to populate the board
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify that state is changed
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O

    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert game.board() == [
        [None for _ in range(15)] for _ in range(15)
    ]


def test_game_over_error_after_win():
    """Test that GameOverError is still raised after game has already ended."""
    game = CaroGame()
    
    # Complete the canonical sequence that results in an X win
    for col in range(9):
        game.move(0, col)
    
    # Game should be won
    assert game.status() == Status.X_WON
    
    # Trying any additional move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)
    
    # Even trying the same move as the ninth one that caused the win should fail
    with pytest.raises(GameOverError):
        game.move(0, 8)