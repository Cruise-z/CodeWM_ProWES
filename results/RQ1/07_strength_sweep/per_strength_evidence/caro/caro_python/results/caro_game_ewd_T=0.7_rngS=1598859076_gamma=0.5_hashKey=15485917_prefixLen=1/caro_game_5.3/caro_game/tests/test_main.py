"""Automated tests for the Caro game runtime and core behavior.

These tests cover:
- Runtime wiring: import and execution of the canonical demo
- Validation precedence: GameOverError before other checks
- Canonical nine-move horizontal win: no win before ninth, immediate win on ninth
- Reset behavior: restores clean initial state
- Error paths: InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and achieves X win."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error_before_other_checks():
    """Test GameOverError raised before other validations when game is over."""
    game = CaroGame()
    # First make a valid move
    game.move(7, 7)
    # Then make another valid move
    game.move(8, 8)
    # Now win the game
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)  # This should make X win
    
    assert game.status() == Status.X_WON
    
    # Attempting another move should now raise GameOverError before checking bounds/emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_for_bounds():
    """Test InvalidMoveError raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col


def test_validation_precedence_invalid_move_error_for_occupied_cell():
    """Test InvalidMoveError raised for occupied cell moves on IN_PROGRESS game."""    
    game = CaroGame()
    
    # Make an initial move
    game.move(7, 7)
    # Try to move to the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the specific sequence leads to a win on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0

    # Execute canonical moves step by step
    game.move(7, 0)  # Player X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 0)  # Player O
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 1)  # Player X
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 1)  # Player O
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 2)  # Player X
    assert len(game.history()) == 5
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 2)  # Player O  
    assert len(game.history()) == 6
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 3)  # Player X
    assert len(game.history()) == 7
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(8, 3)  # Player O
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 4)  # Player X - this wins!
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X

    # Perform a couple moves first
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O
    
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Validate board is clear (check a single position)
    assert game.board()[7][0] is None 
    assert game.board()[8][0] is None
    
    # Try a simple valid move
    game.move(7, 0)  # Player X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS