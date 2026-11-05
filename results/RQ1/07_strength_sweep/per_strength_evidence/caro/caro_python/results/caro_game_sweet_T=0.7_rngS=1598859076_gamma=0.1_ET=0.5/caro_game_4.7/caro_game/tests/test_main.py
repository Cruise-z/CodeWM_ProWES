"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that runtime wiring works and produces expected canonical win."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board state reflects the final position
    board_state = final_game.board()
    # Check that the winning row has 5 consecutive X's
    winning_row = board_state[7]  # The row where the win occurs
    x_count = sum(1 for cell in winning_row[6:11] if cell == Player.X)
    assert x_count == 5


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # X should have won, so game state is no longer IN_PROGRESS
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)
    
    # Reset the game for next test
    game.reset()
    
    # Now test that InvalidMoveError is raised for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    # Reset the game for next test
    game.reset()
    
    # Test InvalidMoveError for occupied cell (while game is IN_PROGRESS)
    game.move(7, 6)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence correctly ends on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Move sequence that leads to horizontal win on ninth move
    moves = [
        (7, 6),   # X
        (6, 6),   # O 
        (7, 7),   # X
        (6, 7),   # O
        (7, 8),   # X
        (6, 8),   # O
        (7, 9),   # X
        (6, 9),   # O
        (7, 10)   # X - should win!
    ]
    
    # After 8 moves, game should still be in progress
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9 should end the game with X as winner
    game.move(moves[8][0], moves[8][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [(7, 6), (6, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X started, so O should be current
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should restart with first player

    
def test_error_paths() -> None:
    """Test various error scenarios."""
    game = CaroGame(first_player=Player.X)
    
    # Test GameOverError
    # Win the game first
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # X wins
    
    # Any further move should now raise GameOverError
    with pytest.raises(GameOverError):
        game.move(8, 8)
        
    # Test InvalidMoveError
    # Reset the game first
    game.reset()
    
    # Move is out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too large for 15x15 board
        
    # Move is out of bounds - negative
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    # Move is out of bounds - negative column
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    # Move is out of bounds - negative both
    with pytest.raises(InvalidMoveError):
        game.move(-1, -1)  # Both negative
        
    # Move is on occupied cell (while in progress)
    game.move(7, 6)  # Move is legal
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to occupy cell again