"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # Player O's turn was expected but blocked by win


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before other checks when game is finished."""
    game = CaroGame()
    
    # Complete a game with a win
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8),
        (7, 9)  # Ninth move completes horizontal win for X
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError on out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board edge
    
    # Test occupied cell
    game.move(7, 7)  # First move OK
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same cell occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the first 8 moves - no win expected
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Ninth move completes horizontal win for X
    game.move(7, 9)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    

def test_reset_behavior() -> None:
    """Test the reset method returns clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play some moves
    moves = [
        (7, 5), (6, 5), (7, 6)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify non-initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn after X played
    
    # Reset
    game.reset()
    
    # Verify clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.O  # First player restored
    assert game.board() == [[None] * 15 for _ in range(15)]