"""Protocol-level tests for the Caro game demo and core functionality.

These tests validate:
- Runtime wiring: import and execution of Main.py
- Canonical nine-move horizontal win behavior
- Validation precedence (GameOverError before other checks)
- Reset behavior restoring initial state
- Proper exception handling for invalid moves
"""

import sys
from typing import List

# Test imports
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs and ends with X_WON status after nine moves."""
    # Capture output by monkeypatching print
    original_print = print
    output_lines: List[str] = []

    def mock_print(*args, **kwargs):
        output_lines.append(" ".join(str(arg) for arg in args))

    try:
        print = mock_print
        run_demo()
        assert len(output_lines) == 1
        assert output_lines[0] == "Status: X_WON"
    finally:
        print = original_print


def test_validation_precedence() -> None:
    """Test validation order: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # First, win the game
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5)
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify game is won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now attempt to make move on finished game
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Attempt to make move on finished game with out of bounds
    try:
        game.move(20, 20)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Attempt to make move on finished game to occupied space
    try:
        game.move(7, 6)  # Already occupied by X
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Verify that game remains in win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise nine-move sequence to trigger X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (8, 7), (5, 7), (4, 7)
    ]
    
    # Play the sequence step by step
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        if i < 8:  # Not the last move
            # Game shouldn't have ended yet
            assert game.status() == Status.IN_PROGRESS
        else:  # Ninth (final) move
            # Game should be won by X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            
            # Verify the last move is recorded
            last_move = game.history()[-1]
            assert last_move.row == 4
            assert last_move.col == 7
            assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (8, 7), (5, 7), (4, 7)
    ]
    
    # Play the sequence to reach a terminal game
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have a terminal game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Next player would have been O if continuing
    assert game.board() is not None
    
    # Reset game
    game.reset()

    # Verify that after reset:
    # - Status is IN_PROGRESS
    # - Winner is None
    # - History is cleared
    # - Current player is first_player (Player.X)
    # - Board is clear (should match empty board)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() is not None
    
    # Verify that the board looks empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_out_of_bounds_moves() -> None:
    """Test InvalidMoveError is thrown for out of bounds moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    out_of_bound_moves = [
        (-1, 0),
        (0, -1),
        (15, 0),
        (0, 15),
        (16, 16)
    ]
    
    for row, col in out_of_bound_moves:
        try:
            game.move(row, col)
            assert False, f"Should have failed for coordinates ({row}, {col})"
        except InvalidMoveError:
            pass  # expected

    # Verify that game remains in progress
    assert game.status() == Status.IN_PROGRESS


def test_occupied_space_moves() -> None:
    """Test InvalidMoveError is thrown for occupied space moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # First make a legitimate move
    game.move(7, 7)
    
    # Now try to place another stone at the same location
    try:
        game.move(7, 7)
        assert False, "Should fail when trying to place on already occupied space"
    except InvalidMoveError:
        pass  # expected

    # Verify that game remains in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Verify that the board hasn't changed
    board = game.board()
    assert board[7][7] == Player.X
    assert game.history()[-1].player == Player.X
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 7