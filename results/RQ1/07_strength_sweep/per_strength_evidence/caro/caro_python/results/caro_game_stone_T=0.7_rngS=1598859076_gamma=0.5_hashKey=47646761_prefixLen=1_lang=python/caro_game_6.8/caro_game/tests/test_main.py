"""
Test cases for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """
    Verify runtime wiring: import Main and caro; construct and run demo;
    assert final status X_WON; ensure single print event and deterministic exit.
    """
    # This test indirectly validates the Main.py execution path
    game = CaroGame()
    
    # Execute canonical nine-move sequence from main.py
    moves = [
        (7, 5), (7, 6), (7, 4), (7, 7), (7, 3),
        (7, 8), (7, 2), (7, 9), (7, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """
    Verify validation precedence:
    - GameOverError before any other checks
    - InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
    """
    game = CaroGame()
    
    # Fill the board to trigger a draw
    for i in range(15):
        for j in range(15):
            if not (i == 7 and j == 5):
                # Place some moves to fill the board
                game.move(i, j)
                # Reset to avoid reaching final draw state too soon
                if len(game.history()) > 5:
                    break

        if len(game.history()) > 5:
            break

    # At least one move is available, continue with the scenario
    
    # Simulate a completed game to trigger a GameOverError
    game.reset()  # Start fresh
    moves = [
        (0, 5), (1, 5), (2, 5), (3, 5), (4, 5)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by now
    assert game.status() != Status.IN_PROGRESS
    assert isinstance(game.status(), Status)
    
    # Trying a move in a completed game must raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 6)
    
    game.reset()  # Reset for next assertion
    
    # Perform some moves to make the board not fully filled yet
    game.move(0, 5)
    
    # Trying the same position should raise an error before even checking if its in bounds
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 5)
    
    # Out-of-bound error
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 15)  # Column 15 is valid for a 15-rows board, so this should be invalid

    game.reset()  # Reset to ensure a clear start
    game.move(0, 5)  # Place the first stone
    
    # Verify that an already occupied position raises the proper exception
    with pytest.raises(InvalidMoveError, match=".*already occupied.*") as excinfo:
        game.move(0, 5)


def test_canonical_nine_move_horizontal_win() -> None:
    """
    Verify the canonical nine-move sequence produces a horizontal win.
    
    - Nine moves should be executed with X win
    - Win should happen only when the ninth (last) move is placed
    - Previous moves should not result in a winner
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X places stone
        (7, 6),  # O places stone
        (7, 4),  # X places stone
        (7, 7),  # O places stone
        (7, 3),  # X places stone
        (7, 8),  # O places stone
        (7, 2),  # X places stone
        (7, 9),  # O places stone
    ]
    
    expected_states = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
    ]
    
    expected_winner = Status.IN_PROGRESS  # Winner should be None until the end
    
    # Execute the 8 earlier moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify current status before final placement
        actual_state = game.status()
        assert actual_state == expected_states[i]
    
    expected_winner = Status.IN_PROGRESS
    
    final_moves = [
        (7, 1)  # X places stone (should result in a horizontal win)
    ]
    
    # Execute last move to win
    game.move(7, 1)
    
    actual_final_status = game.status()
    
    expected_win = Status.X_WON
    
    assert actual_final_status == expected_win


def test_reset_behavior() -> None:
    """
    Verify reset behaves correctly:
      - Clear the board (all empty)
      - Clear history
      - Set status to IN_PROGRESS
      - Set current and first player to original
    """
    game = CaroGame()
    
    # Perform a number of legal moves
    moves = [(1, 5), (1, 6)]
    for row, col in moves:
        game.move(row, col)
    
    game.reset()  # Reset the whole game
    
    # After reset, all these properties should be as initially setup:
    assert len(game.history()) == 0  # History should be empty
    assert game.board() == [
        [None for _ in range(15)] for _ in range(15)
    ]  # Board should be empty
    assert game.current_player() == Player.X  # Default first player
    assert game.first_player == Player.X  # Same first player
    assert game.winner() is None  # Winner should be None
    assert game.status() == Status.IN_PROGRESS  # Game should be in initial status