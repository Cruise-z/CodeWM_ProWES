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
    """Test that Main.run_demo() executes the canonical sequence and achieves X win."""
    game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is O (since X went first and won)
    assert game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    
    # Make 9 moves to reach the canonical sequence that ends in X win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and unoccupied, game is over
    game.reset()  # Reset to initial state
    assert game.status() == Status.IN_PROGRESS
    game.move(0, 0)  # This should work
    assert game.status() == Status.IN_PROGRESS  # Game continues
    
    # After game ends due to win, any further move must fail with GameOverError
    game.reset()  # Reset to initial again
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 5), (6, 5), (7, 8), (6, 8)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point, next move will be X to win
    assert game.current_player() == Player.X
    game.move(7, 9)  # This should cause X win
    
    assert game.status() == Status.X_WON
    
    # Next attempt to play should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors_during_in_progress() -> None:
    """Test that InvalidMoveError is raised for out-of-bound and occupied moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Out-of-bound move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Valid move followed by occupied move should raise InvalidMoveError
    game.move(0, 0)  # This should work
    assert game.current_player() == Player.O  # X played first, now O's turn
    
    # Trying to play at the same spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence that produces a horizontal win for X."""
    game = CaroGame()
    
    # Sequence of moves that results in a horizontal win for X on the ninth move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)  # This move forms a horizontal line of 5 for X
    ]
    
    # Verify game starts properly
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Execute each move in order
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify that each move doesn't produce a win until the ninth one
        if i < 8:  # Not the ninth (last) move
            assert game.status() == Status.IN_PROGRESS, f"Game shouldn't end after move {i+1}"
            assert len(game.history()) == i + 1
        else:  # This is the ninth (last) move
            assert game.status() == Status.X_WON, "The ninth move should result in X win"
            assert len(game.history()) == 9
    
    # Verify the final player is O since the current player is switched only if not game over
    # X played last, so the current player should be O
    assert game.current_player() == Player.O


def test_reset_behavior() -> None:
    """Test that reset clears state correctly and restores initial setup."""
    game = CaroGame()
    
    # Perform some moves to get a non-initial state
    moves = [
        (0, 0), (1, 1), (2, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the state has changed
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # O's turn after X played
    
    game.reset()  # Reset the board
    
    # Verify reset restored clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # X should start again
    assert game.winner() is None
    
    # Verify the board is fully empty
    matrix = game.board()
    for row in range(len(matrix)):
        for col in range(len(matrix[row])):
            assert matrix[row][col] is None
    
    # Verify resetting works again
    game.reset()
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None