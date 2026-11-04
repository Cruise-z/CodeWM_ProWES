"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # Player O's turn would have been next


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Play until win
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)
    
    # Even valid coordinates should fail
    with pytest.raises(GameOverError):
        game.move(1, 0)
    
    # Game state unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # First move OK
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite

    # Game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the first 8 moves without a win
    for i in range(8):
        game.move(0, i)
        # After each move, game should be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should create a horizontal win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Current player should be O (since game ended after X's move)
    assert game.current_player() == Player.O


def test_reset_behavior() -> None:
    """Test reset functionality restores clean initial state."""
    game = CaroGame()
    
    # Play some moves
    moves = [(0, i) for i in range(5)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.winner() is None
    
    # Reset
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]