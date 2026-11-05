"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations if game is over."""
    game = run_demo()  # This results in a completed game state
    
    # Attempting to make a move on a completed game should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game is in progress for the fresh game test below
    fresh_game = CaroGame()
    
    # Invalid move - out of bounds
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)
    
    # Invalid move - out of bounds (column)
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 15)
    
    # Invalid move -occupied cell
    fresh_game.move(0, 0)  # Make one valid move
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that demonstrates a horizontal win."""
    expected_history = [
        (7, 5, Player.X),
        (8, 5, Player.O),
        (7, 6, Player.X),
        (8, 6, Player.O),
        (7, 7, Player.X),
        (8, 7, Player.O),
        (7, 8, Player.X),
        (8, 8, Player.O),
        (7, 9, Player.X),
    ]
    
    game = run_demo()
    history = [(m.row, m.col, m.player) for m in game.history()]
    
    assert history == expected_history
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.board()[0][0] == Player.X
    assert game.board()[1][1] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    expected_board = [[None] * 15 for _ in range(15)]
    assert game.board() == expected_board