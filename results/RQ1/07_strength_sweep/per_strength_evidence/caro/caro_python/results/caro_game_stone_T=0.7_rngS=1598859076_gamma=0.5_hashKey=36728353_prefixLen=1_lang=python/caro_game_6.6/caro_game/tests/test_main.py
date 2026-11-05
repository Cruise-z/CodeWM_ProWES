""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. The runtime wiring and demo execution in Main.py
2. Core rule/engine behaviors including validation precedence,
   canonical nine-move horizontal win, and reset functionality
"""

import sys
from typing import List

# Test imports
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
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
        assert "Status: X_WON" in output_lines[0]
        print = original_print
    except Exception as e:
        print = original_print
        raise e


def test_validation_precedence() -> None:
    """Test validation order: GameOverError before other checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First make a few legitimate moves
    game.move(7, 6)
    game.move(7, 7)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now make a winning move to end the game
    game.move(7, 8)  # Creates horizontal win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after win should raise GameOverError
    try:
        game.move(7, 9)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Verify the board hasn't changed
    board = game.board()
    assert board[7][6] == Player.X
    assert board[7][7] == Player.O
    assert board[7][8] == Player.X
    assert game.history()[-1].player == Player.X


def test_invalid_moves_out_of_bounds() -> None:
    """Test InvalidMoveError is correctly raised for out of bounds moves in IN_PROGRESS games."""
    game = CaroGame(size=3, first_player=Player.X)  # Small board for easier testing
    
    try:
        game.move(-1, 0)  # Invalid: row too low
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(3, 0)  # Invalid: row too high
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, -1)  # Invalid: col too low
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, 3)  # Invalid: col too high
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Verify the board is still empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_invalid_moves_occupied() -> None:
    """Test InvalidMoveError is correctly raised for occupied moves in IN_PROGRESS games."""
    game = CaroGame(size=3, first_player=Player.X)
    
    # Occupy some positions
    game.move(0, 0)
    game.move(1, 1)
    
    try:
        game.move(0, 0)  # Already occupied
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(1, 1)  # Already occupied
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Verify the board hasn't changed
    board = game.board()
    assert board[0][0] == Player.X
    assert board[1][1] == Player.O
    assert game.history()[-1].player == Player.O
    assert game.history()[-1].row == 1
    assert game.history()[-1].col == 1
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise canonical nine-move horizontal win behavior."""
    game = CaroGame(size=15, first_player=Player.X)
    
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    
    for i, (r, c) in enumerate(moves[:-1]):
        game.move(r, c)
        # Verify we haven't won yet before last move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the last move which should result in win
    last_row, last_col = moves[-1]
    try:
        game.move(last_row, last_col)
    except GameOverError:
        pass  # We expect this to happen after win
    
    expected_status = Status.X_WON
    assert game.status() == expected_status
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    initial_size = 15
    initial_first_player = Player.O
    
    # Start with a game
    original_game = CaroGame(size=initial_size, first_player=initial_first_player)
    
    # Do a few moves
    original_game.move(7, 6)
    original_game.move(7, 7)
    
    win_game = CaroGame(size=initial_size, first_player=initial_first_player)
    win_game.move(7, 6)
    win_game.move(7, 7)
    win_game.move(7, 8)
    win_game.move(7, 9)
    win_game.move(7, 5)
    win_game.move(7, 4)
    
    original_game.reset()  # Reset it
    
    reset_game = CaroGame(size=initial_size, first_player=initial_first_player)
    
    # After reset, state matches fresh initialization
    assert original_game.board() == reset_game.board()
    assert original_game.current_player() == reset_game.current_player()
    assert original_game.status() == reset_game.status()
    assert original_game.winner() == reset_game.winner()
    assert original_game.history() == reset_game.history()

    # But after reset, it should be in progress and no history
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0

    # Game properties should match between reset and freshly created
    assert original_game.current_player() == reset_game.current_player()
    assert original_game.history() == reset_game.history()
     
    for ri, row in enumerate(original_game.board()):
        for ci, item in enumerate(row):
            assert original_game.board()[ri][ci] == reset_game.board()[ri][ci]