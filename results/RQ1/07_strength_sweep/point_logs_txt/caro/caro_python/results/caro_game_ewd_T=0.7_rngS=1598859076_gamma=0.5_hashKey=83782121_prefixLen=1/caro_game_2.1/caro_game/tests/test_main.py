"""Test cases for the Caro game implementation and Main.py runtime demo."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.py runtime wiring works correctly."""
    # Import and run the demo
    game = run_demo()
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history length
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Complete a win condition
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # State should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to move to an already occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to reoccupy same cell
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in an X win on the ninth move."""
    game = CaroGame()
    
    # The sequence from Main.py that creates a horizontal win for X on move 9
    moves = [
        (7, 5),  # X places at center-left
        (7, 6),  # O places adjacent to X
        (7, 7),  # X places next to previous X
        (7, 8),  # O places adjacent to previous O
        (7, 9),  # X places next to previous X
        (7, 10), # O places adjacent to previous O
        (7, 11), # X places next to previous X
        (7, 12), # O places adjacent to previous O
        (7, 13), # X places to complete five in a row (horizontal)
    ]
    
    # Simulate first 8 moves - no win expected
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Verify no win after first 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # Perform the 9th move - should result in win for X
    game.move(*moves[-1])  # Last move
    
    # Verify win occurred
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Final player should be O (since X just moved)
    assert game.current_player() == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Perform some moves to change the state
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X played last, so O's turn
    
    # Reset the game
    game.reset()
    
    # Verify clean state restoration
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Try making a move after reset
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS