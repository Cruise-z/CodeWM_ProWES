"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that Main.run_demo correctly executes the canonical sequence and wins."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Play enough moves to reach the final state
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10), # X move 5 - completes a horizontal line of 5 X's
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game status is X_WON
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even though (0, 0) is valid position, since the game is over,
    # GameOverError takes precedence over InvalidMoveError
    assert game.status() == Status.X_WON


def test_invalid_move_errors_during_in_progress() -> None:
    """Test that invalid move errors are raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Play a single move to ensure game is in progress
    game.move(7, 6)
    
    # Out-of-bound move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond the board size (15x15)
    
    # Trying to occupy an already filled position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Position is occupied

    # Verify the state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_reset_behavior() -> None:
    """Test that reset clears the board, history, and restores initial conditions."""
    game = CaroGame()
    
    # Perform some moves
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved forward
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # After reset, game should be pristine
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence leads to an immediate X win on the ninth move."""
    game = CaroGame()
    
    # Execute the exact canonical sequence from main
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10), # X move 5 - completes a horizontal line of 5 X's
    ]
    
    # Track status before each move
    expected_statuses = [
        Status.IN_PROGRESS,  # After 1st move
        Status.IN_PROGRESS,  # After 2nd move
        Status.IN_PROGRESS,  # After 3rd move
        Status.IN_PROGRESS,  # After 4th move
        Status.IN_PROGRESS,  # After 5th move
        Status.IN_PROGRESS,  # After 6th move
        Status.IN_PROGRESS,  # After 7th move
        Status.IN_PROGRESS,  # After 8th move
        Status.X_WON,        # After 9th move - win condition met
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == expected_statuses[i]
    
    # Final verification
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Remainder doesn't change after win