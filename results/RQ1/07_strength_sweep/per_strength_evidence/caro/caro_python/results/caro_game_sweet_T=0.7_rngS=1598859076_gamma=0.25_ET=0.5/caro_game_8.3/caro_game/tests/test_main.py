"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py's run_demo executes correctly and returns a terminal game state."""
    final_game = run_demo()
    
    # Verify final state is a win for X
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations if game is over."""
    game = run_demo()
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cell."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
        
    # Test occupied cell raises InvalidMoveError
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence behaves correctly."""
    game = CaroGame()
    
    # Make first 8 moves without winning
    for i in range(8):
        player = Player.X if i % 2 == 0 else Player.O
        move_col = i
        game.move(7, move_col)
        # Game should remain in progress through 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make winning move - ninth move completes a line of 5
    game.move(7, 8)  # X wins by completing horizontal line
    
    # Game should be in X_WON state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # X as first player by default
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None