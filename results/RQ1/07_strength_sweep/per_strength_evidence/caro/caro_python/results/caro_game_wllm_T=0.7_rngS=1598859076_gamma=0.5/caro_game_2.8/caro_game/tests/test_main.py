"""Automated tests for the Caro game runtime and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (the winner)
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON after 9 moves
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence that results in a horizontal X win."""
    # The sequence that leads to X winning horizontally
    game = CaroGame(first_player=Player.X)
    
    # These are the moves that result in a horizontal win for X
    # Sequence that makes a line from (7,4) to (7,8) 
    moves = [(7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7), (7, 8)]
    
    # Play the moves one by one, checking intermediate statuses
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last one
        game.move(row, col)
        # Game should still be in progress before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move - should result in X win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with canonical sequence
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # After reset, board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared  
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be the first player
    assert game.current_player() == Player.X