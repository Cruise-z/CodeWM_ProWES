"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()
    
    # Try to make a move after game is already over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell


def test_canonical_nine_move_win() -> None:
    """Test that canonical nine-move horizontal X win happens on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to horizontal win
    moves = [(7, 0), (7, 2), (7, 3), (7, 4), (7, 5), 
             (7, 6), (7, 7), (7, 8), (7, 1)]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last one
        game.move(row, col)
        # After each move, game should be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move that results in a win
    game.move(*moves[-1])  # Last move that causes X win
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test resetting the game brings it back to initial clean state."""
    # Start with a completed game
    final_game = run_demo()
    
    # Reset the game
    final_game.reset()
    
    # Check board is cleared
    board_state = final_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check game state is reset
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert len(final_game.history()) == 0
    assert final_game.current_player() == Player.X