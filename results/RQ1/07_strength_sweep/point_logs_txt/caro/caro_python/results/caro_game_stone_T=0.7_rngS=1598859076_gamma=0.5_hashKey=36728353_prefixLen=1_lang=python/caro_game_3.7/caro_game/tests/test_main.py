"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and ends with X_WON."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    # Complete the game with a win
    moves = [
        (7, 3), (6, 3), (7, 4), (6, 4),
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now
    assert game.status() == Status.X_WON
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied cell move
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first eight moves (no win)
    moves = [
        (7, 3), (6, 3), (7, 4), (6, 4),
        (7, 5), (6, 5), (7, 6), (6, 6)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Now make the ninth move which should result in a win
    game.move(7, 7)
    # After ninth move, X should have won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves
    moves = [
        (7, 3), (6, 3), (7, 4), (6, 4),
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have a winner and non-empty history
    assert game.status() == Status.X_WON
    assert len(game.history()) > 0
    assert game.winner() is not None
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify the history is cleared
    assert len(game.history()) == 0
    
    # Verify the status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the winner is None
    assert game.winner() is None
    
    # Verify the current player is the first player
    assert game.current_player() == Player.X