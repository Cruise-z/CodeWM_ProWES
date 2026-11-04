"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Assert that the final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WIN
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 2)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out of bounds moves (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell (should raise InvalidMoveError)
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid, occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test that canonical moves result in X win only on the ninth move."""
    game = CaroGame()
    
    # Play first 8 moves (no winners)
    moves = [(0, i) for i in range(8)]
    for row, col in moves:
        game.move(row, col)
        
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8

    # Play ninth move that creates a win
    game.move(0, 8)  # Should cause X win horizontally at (0, 0)-(0, 4)

    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
 

def test_reset_behavior():
    """Test that reset brings the game back to its initial clean state.""" 
    game = run_demo()  # Start with canonical moves leading to win
    
    # Reset the game to clear it
    game.reset()
    
    # Assert that reset brings back to pristine state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    assert game.history() == []  # History cleared
    assert game.board() == [[None] * 15 for _ in range(15)]  # Board empty