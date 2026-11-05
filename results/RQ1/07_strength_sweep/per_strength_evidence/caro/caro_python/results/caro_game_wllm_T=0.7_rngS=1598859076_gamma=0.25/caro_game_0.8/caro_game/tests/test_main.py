"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Play until win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is valid, it should still raise GameOverError
    # Create a new game to test this
    game2 = CaroGame()
    game2.move(0, 0)  # Valid move
    
    # Now try to make another move when game is already over due to draw (full board)
    # First fill the board except one spot
    for i in range(15):
        for j in range(15):
            if (i, j) != (0, 1):  # Leave one spot empty
                try:
                    game2.move(i, j)
                except InvalidMoveError:
                    pass  # Some moves might be invalid due to constraints
    
    # Force a draw condition (fill remaining spots)
    game2.move(0, 1)  # This should cause a draw
    
    assert game2.status() == Status.DRAW
    
    # Try to make another move after draw
    with pytest.raises(GameOverError):
        game2.move(1, 1)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves (no win)
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move that causes a win
    game.move(7, 2)  # X - wins here
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a game and play some moves
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset behavior
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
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
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell again