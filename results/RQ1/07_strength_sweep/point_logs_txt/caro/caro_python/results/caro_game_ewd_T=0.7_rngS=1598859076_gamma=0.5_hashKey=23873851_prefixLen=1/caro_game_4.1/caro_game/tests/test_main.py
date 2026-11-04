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


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 2), (7, 8), (7, 1), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Play a valid move to occupy a cell
    game.move(7, 7)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move horizontal win occurs on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 2), (7, 8), (7, 1)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move, which should result in a win
    game.move(7, 9)  # This should create a line of 5 in a row
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to establish non-empty board and history
    moves = [(7, 3), (7, 4), (7, 5), (7, 6)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify non-empty board and history
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game state is restored to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X