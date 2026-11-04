"""Test cases for the Caro game main runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)  # This should cause X to win
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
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
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Apply the exact canonical sequence from the design
    canonical_moves = [
        (7, 0),  # X: move 1
        (6, 0),  # O: move 2
        (7, 1),  # X: move 3
        (6, 1),  # O: move 4
        (7, 2),  # X: move 5
        (6, 2),  # O: move 6
        (7, 3),  # X: move 7
        (6, 3),  # O: move 8
        (7, 4),  # X: move 9 -> win!
    ]
    
    # Apply moves and verify no win until last move
    for i, (row, col) in enumerate(canonical_moves):
        game.move(row, col)
        
        # Check that we haven't won before the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The 9th move should result in X win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Start with a game that has some moves
    game = CaroGame()
    
    # Apply a few moves
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify game is restored to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Check that board is empty (by checking one cell)
    assert game.board()[7][0] is None
    assert game.board()[6][0] is None
    assert game.board()[7][1] is None