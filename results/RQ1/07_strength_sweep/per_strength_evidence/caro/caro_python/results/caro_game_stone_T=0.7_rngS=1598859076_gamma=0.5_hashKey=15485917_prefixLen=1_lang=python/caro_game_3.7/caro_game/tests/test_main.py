"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and executes correctly."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # Play until game ends
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2)]
    for row, col in moves:
        game.move(row, col)
        
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 2)
        
    # Game state should be unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 5


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves."""
    game = CaroGame()
    
    # Make a valid move
    game.move(0, 0)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
        
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to X win on ninth move
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Should win here
    ]
    
    # Play through all moves except last
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Should not have won before the final move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Play last move
    game.move(moves[-1][0], moves[-1][1])
    
    # Should have won
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 0)
    
    # Reset
    game.reset()
    
    # Should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]