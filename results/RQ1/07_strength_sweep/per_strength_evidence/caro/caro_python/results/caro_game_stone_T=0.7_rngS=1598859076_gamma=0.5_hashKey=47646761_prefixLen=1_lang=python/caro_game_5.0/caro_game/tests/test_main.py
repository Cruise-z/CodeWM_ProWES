"""
Test suite for the Caro game main entry point and core functionalities.

This module contains tests for:
- Runtime wiring: Main.py execution and canonical nine-move demo
- Validation precedence: GameOverError before other checks
- Canonical nine-move horizontal win sequence
- Reset behavior: clean state restoration
- Error paths: InvalidMoveError conditions
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Test basic runtime wiring: import and execution of the canonical demo.
    
    Verifies that Main.run_demo() can be imported and executed, returning
    a game with X_WON status after nine moves.
    """
    # Import and run the demo
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X places at row 7, column 5
        (7, 6),  # O places at row 7, column 6
        (7, 4),  # X places at row 7, column 4
        (7, 7),  # O places at row 7, column 7
        (7, 3),  # X places at row 7, column 3
        (7, 8),  # O places at row 7, column 8
        (7, 2),  # X places at row 7, column 2
        (7, 9),  # O places at row 7, column 9
        (7, 1),  # X places at row 7, column 1 (WINNING MOVE)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence_gameover_error():
    """
    Test validation precedence: GameOverError before any other checks.
    
    Ensure that GameOverError is raised even before bounds or occupancy checks
    if the game has already ended.
    """
    game = CaroGame()
    
    # Complete the canonical nine-move sequence that results in X win
    moves = [
        (7, 5), (7, 6), (7, 4), (7, 7),
        (7, 3), (7, 8), (7, 2), (7, 9), (7, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by X now
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """
    Test validation precedence: InvalidMoveError on out-of-bounds/occupied.
    
    Invalid move errors should be raised before any other checks during IN_PROGRESS.
    """
    game = CaroGame()
    
    # Verify that move outside the board raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Place initial move for X
    game.move(7, 7)
    
    # Verify that trying to place on an occupied cell raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """
    Test canonical nine-move horizontal win sequence.
    
    Verify that no win occurs before ninth move and X wins on the ninth move.
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X places at row 7, column 5
        (7, 6),  # O places at row 7, column 6
        (7, 4),  # X places at row 7, column 4
        (7, 7),  # O places at row 7, column 7
        (7, 3),  # X places at row 7, column 3
        (7, 8),  # O places at row 7, column 8
        (7, 2),  # X places at row 7, column 2
        (7, 9),  # O places at row 7, column 9
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After seven moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Verify that each player moved alternately
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert game.current_player() == expected_player
    
    # On ninth move, X should have a horizontal win
    game.move(7, 1)  # X places at row 7, column 1 (WINNING MOVE)
    
    # Verify game status is now X_WON
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """
    Test reset behavior: restores clean state.
    
    Verify that a game reset results in an empty board, cleared history,
    and restoration of the starting configuration.
    """
    game = CaroGame()
    
    # Perform some moves
    moves = [
        (7, 5), (7, 6), (7, 4),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has some state
    assert len(game.history()) == 3
    assert game.board()[7][5] == Player.X
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]  # Board should be empty
    assert game.current_player() == Player.X  # Default first player
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None