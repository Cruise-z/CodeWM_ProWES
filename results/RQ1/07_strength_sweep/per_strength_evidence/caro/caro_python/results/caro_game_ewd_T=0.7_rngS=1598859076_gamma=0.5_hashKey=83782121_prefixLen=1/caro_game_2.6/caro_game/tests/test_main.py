"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since game is over)
    assert final_game.current_player() == Player.X
    
    # Verify board is not empty (should have 9 moves)
    board_state = final_game.board()
    non_empty_count = sum(
        1 for row in board_state for cell in row if cell is not None
    )
    assert non_empty_count == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves until game ends (we'll make 9 moves to get X_WON)
    # Sequence: X(7,0), O(7,5), X(7,1), O(7,6), X(7,2), O(7,7), X(7,3), O(7,8), X(7,4)
    game.move(7, 0)  # X move
    game.move(7, 5)  # O move
    game.move(7, 1)  # X move
    game.move(7, 6)  # O move
    game.move(7, 2)  # X move
    game.move(7, 7)  # O move
    game.move(7, 3)  # X move
    game.move(7, 8)  # O move
    game.move(7, 4)  # X move - this should cause a win
    
    # At this point, the game should be won by X, so any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Also check that we can't make moves that would otherwise be valid if game was in progress
    # But since game is over, GameOverError takes precedence before invalid move validation
    # So even a clearly out-of-bounds move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine move sequence results in a horizontal win for X."""
    # Get the final game state from our demo
    final_game = run_demo()
    
    # Verify game is in X_WON status
    assert final_game.status() == Status.X_WON
    
    # Verify winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify history length
    assert len(final_game.history()) == 9
    
    # Verify specific moves were made in expected order
    # The sequence is: X(7,0), O(7,5), X(7,1), O(7,6), X(7,2), O(7,7), X(7,3), O(7,8), X(7,4)
    history = final_game.history()
    expected_moves = [
        (7, 0, Player.X),
        (7, 5, Player.O),
        (7, 1, Player.X),
        (7, 6, Player.O),
        (7, 2, Player.X),
        (7, 7, Player.O),
        (7, 3, Player.X),
        (7, 8, Player.O),
        (7, 4, Player.X)
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        assert history[i].row == row
        assert history[i].col == col
        assert history[i].player == player


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Save original state
    original_board = original_game.board()
    original_status = original_game.status()
    original_winner = original_game.winner()
    original_history = original_game.history()
    original_player = original_game.current_player()
    
    # Modify the game state
    original_game.move(7, 0)  # X move
    original_game.move(7, 5)  # O move
    # Continue making moves until we get to some intermediate stage
    # Not important to get to win, just to have some changes
    
    # Now reset
    original_game.reset()
    
    # Check reset conditions
    reset_board = original_game.board()
    reset_status = original_game.status()
    reset_winner = original_game.winner()
    reset_history = original_game.history()
    reset_player = original_game.current_player()
    
    # Board should be empty (no moves played)
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Status should be IN_PROGRESS
    assert reset_status == Status.IN_PROGRESS
    
    # Winner should be None
    assert reset_winner is None
    
    # History should be empty
    assert len(reset_history) == 0
    
    # Current player should be first player (Player.X)
    assert reset_player == Player.X
    
    # Size should remain the same if not overridden
    # Let's check with a specific size to be safe
    size_game = CaroGame(size=10)
    size_game.move(5, 5)
    size_game.reset()
    assert size_game.board() == [[None] * 10 for _ in range(10)]
    assert size_game.status() == Status.IN_PROGRESS
    assert size_game.current_player() == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Valid move (within bounds, empty cell)
    game.move(7, 7)  # X move at center of board
    
    # Try to make a move at same position (invalid - occupied)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same cell as previously moved
    
    # Try to make a move at out-of-bounds position (invalid)
    with pytest.raises(InvalidMoveError):
        game.move(20, 10)  # Out of bounds
    
    # Try to make a move at another out-of-bounds position (invalid)
    with pytest.raises(InvalidMoveError):
        game.move(10, 20)  # Out of bounds
    
    # Try to make a move at negative coordinate (invalid)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 10)  # Negative row coordinate


def test_game_over_error_not_raised_on_valid_moves() -> None:
    """Test that GameOverError is NOT raised for valid moves when game is in progress."""
    game = CaroGame()
    
    # Valid moves should not raise GameOverError
    # X at (7, 0)
    game.move(7, 0)
    # O at (7, 1)
    game.move(7, 1)
    # X at (7, 2)
    game.move(7, 2)
    # O at (7, 3)
    game.move(7, 3)
    # X at (7, 4)
    game.move(7, 4)
    
    # All these moves should succeed without raising GameOverError
    # The game is still in progress (IN_PROGRESS)
    assert game.status() == Status.IN_PROGRESS
    # Now make a move that will create a win for X
    # X at (7, 5)
    # This should create a horizontal line of 5 X's: (7, 0) to (7, 5)
    # So it will trigger a win for X
    game.move(7, 5)
    # Now the status should be X_WON
    assert game.status() == Status.X_WON
    
    # Try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)