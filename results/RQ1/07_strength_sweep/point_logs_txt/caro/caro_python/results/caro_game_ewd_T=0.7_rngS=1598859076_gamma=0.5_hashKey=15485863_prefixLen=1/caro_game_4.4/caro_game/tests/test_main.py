"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the canonical demo runs correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # Creates a won game
    
    # Should raise GameOverError before checking bounds or emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()  # Start fresh game
    
    # Test out-of-bounds move (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on already occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play again at same position


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in X win on ninth move."""
    game = CaroGame()
    
    # Make first 8 moves without winning
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Verify game continues in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make winning ninth move - X should win
    game.move(7, 4)  # X plays at (7, 4) creating a horizontal win
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to pristine initial state."""
    game = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player
    assert game.current_player() == Player.X