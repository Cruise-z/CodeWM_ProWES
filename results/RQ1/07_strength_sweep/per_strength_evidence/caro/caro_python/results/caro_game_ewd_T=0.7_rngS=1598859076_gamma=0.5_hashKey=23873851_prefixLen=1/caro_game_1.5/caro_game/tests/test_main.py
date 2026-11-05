"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to end the game
    moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Should raise GameOverError since game is already over
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move to occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
    ]
    
    # Verify no win before ninth move
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move that causes win
    game.move(7, 8)  # X wins
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 3)
    game.move(7, 4)
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert game.history() == []
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is first player
    assert game.current_player() == Player.X