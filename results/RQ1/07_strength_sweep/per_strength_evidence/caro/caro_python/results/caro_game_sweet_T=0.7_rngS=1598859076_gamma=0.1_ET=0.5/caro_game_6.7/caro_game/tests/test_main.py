"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 13


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X
    game.move(7, 12)  # O
    game.move(7, 13)  # X - This should win
    
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Invalid: already occupied


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Move positions: (row, col) forming a horizontal line 
    moves = [
        (7, 5),   # X
        (7, 6),   # O  
        (7, 7),   # X
        (7, 8),   # O
        (7, 9),   # X
        (7, 10),  # O
        (7, 11),  # X
        (7, 12),  # O
        (7, 13),  # X - This should win
    ]
    
    # Play first 8 moves, expecting no wins
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move to trigger win
    game.move(7, 13)
    
    # At this point, Player X should have won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    
    # Reset the game
    game.reset()
    
    # After reset, state should match initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset again to ensure idempotency
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0