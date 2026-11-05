"""Automated tests for the Caro game runtime and core functionality."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() correctly wires the canonical game flow."""
    final_game: Final[CaroGame] = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    history: Final[list[Move]] = final_game.history()
    assert len(history) == 9
    
    # Verify all moves were made by Player.X
    for move in history:
        assert move.player == Player.X
    
    # Verify the last move was at (0, 8)
    assert history[-1].row == 0
    assert history[-1].col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves: Final[list[tuple[int, int]]] = [
        (0, 0), (1, 0), (0, 1), (1, 1),
        (0, 2), (1, 2), (0, 3), (1, 3),
        (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # History should be unchanged
    assert len(game.history()) == 9


def test_invalid_move_errors_during_gameplay() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail as cell is now occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in an X win only on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win expected
    moves: Final[list[tuple[int, int]]] = [
        (0, 0), (1, 0), (0, 1), (1, 1),
        (0, 2), (1, 2), (0, 3), (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make 9th move - this should result in X win
    game.move(0, 4)  # This creates a horizontal five in a row
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset() properly restores the initial game state."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play a few moves to change the state
    game.move(0, 0)  # X plays
    game.move(1, 1)  # O plays
    game.move(0, 1)  # X plays
    
    # Verify game changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None