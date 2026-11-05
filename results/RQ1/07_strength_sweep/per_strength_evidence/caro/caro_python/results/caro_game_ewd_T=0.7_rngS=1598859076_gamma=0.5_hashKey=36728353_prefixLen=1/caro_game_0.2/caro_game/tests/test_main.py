"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a valid move
    game.move(7, 7)
    
    # Try to make another move while game is in progress - should succeed
    game.move(7, 8)
    
    # Now, try to make a move after game has ended (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Create a fresh game and test out-of-bounds move
    game2 = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Try to make another out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)
    
    # Try to make an occupied cell move - should raise InvalidMoveError
    game3 = CaroGame(first_player=Player.X)
    game3.move(7, 7)  # Make first move
    with pytest.raises(InvalidMoveError):
        game3.move(7, 7)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical moves for horizontal X win
    moves = [
        (7, 5),  # X places at center-left
        (7, 6),  # O places adjacent to X
        (7, 4),  # X places left of previous X
        (7, 7),  # O places adjacent to previous O
        (7, 3),  # X places left of previous X
        (7, 8),  # O places adjacent to previous O
        (7, 2),  # X places left of previous X
        (7, 9),  # O places adjacent to previous O
        (7, 1),  # X places left of previous X - completes five in a row
    ]
    
    # Execute moves one by one and check for win condition
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # On the 9th move, X should win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Create a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Game should have no history
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be back to first player (X)
    assert game.current_player() == Player.X
    
    # Board should be empty (check a few key positions)
    assert game.board()[7][7] is None
    assert game.board()[7][8] is None
    assert game.board()[7][6] is None
    
    # Size should be preserved
    assert len(game.board()) == 15
    assert len(game.board()[0]) == 15


def test_game_over_error_after_win() -> None:
    """Test that GameOverError is raised after a win is detected."""
    game = CaroGame(first_player=Player.X)
    
    # Create a winning sequence
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - win
    ]
    
    # Play through the winning sequence
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)


def test_game_over_error_after_draw() -> None:
    """Test that GameOverError is raised after a draw is detected."""
    game = CaroGame(first_player=Player.X)
    
    # Fill up the board with alternating moves to create a draw scenario
    # We'll just play moves to fill the board to trigger the draw condition
    
    # For simplicity, we'll fill some cells in a pattern that leads to draw
    # Let's say we fill the board such that no one can win but it's full
    
    # First, let's make some moves
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
        (5, 0), (5, 1), (5, 2), (5, 3), (5, 4),
        (6, 0), (6, 1), (6, 2), (6, 3), (6, 4),
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (8, 0), (8, 1), (8, 2), (8, 3), (8, 4),
        (9, 0), (9, 1), (9, 2), (9, 3), (9, 4),
        (10, 0), (10, 1), (10, 2), (10, 3), (10, 4),
        (11, 0), (11, 1), (11, 2), (11, 3), (11, 4),
        (12, 0), (12, 1), (12, 2), (12, 3), (12, 4),
        (13, 0), (13, 1), (13, 2), (13, 3), (13, 4),
        (14, 0), (14, 1), (14, 2), (14, 3), (14, 4),
    ]
    
    # Play all these moves
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be a draw
    assert game.status() == Status.DRAW
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)