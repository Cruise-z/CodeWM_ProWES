"""Automated tests for the Caro game main module and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify history length and types
    history = final_game.history()
    assert len(history) == 9
    for move in history:
        assert isinstance(move, Move)
        assert move.player in (Player.X, Player.O)
    

def test_validation_precedence() -> None:
    """Test that validation checks occur in the correct order."""
    game = CaroGame(first_player=Player.X)
    
    # Make one valid move
    game.move(7, 7)
    
    # Attempt move after game over (should raise GameOverError before other checks)
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Create new game and test InvalidMoveError for out-of-bounds
    game2 = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Create new game and test InvalidMoveError for occupied cell
    game3 = CaroGame(first_player=Player.X)
    game3.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game3.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical sequence
    moves: List[tuple[int, int]] = [
        (7, 5), (8, 5), (7, 6), (8, 6), (7, 7),
        (8, 7), (7, 8), (8, 8), (7, 9)
    ]
    
    # Play first 8 moves - no wins expected
    for i, (row, col) in enumerate(moves[:-1]):  # All but last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play final move - X should win
    game.move(7, 9)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]