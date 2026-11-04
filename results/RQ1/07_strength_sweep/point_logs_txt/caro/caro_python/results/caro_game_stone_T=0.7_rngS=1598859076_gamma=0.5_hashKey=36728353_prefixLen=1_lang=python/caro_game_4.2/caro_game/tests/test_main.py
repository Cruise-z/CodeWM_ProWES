"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import List

from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and run demo, assert final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows a horizontal win for X
    board = final_game.board()
    expected_row = 7
    for col in range(1, 6):  # cols 1-5 should be X
        assert board[expected_row][col] == Player.X
    
    # Verify last move was at (7, 1) by X
    history = final_game.history()
    assert len(history) == 9
    assert history[-1] == Move(row=7, col=1, player=Player.X)


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Play until game ends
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
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
    
    # Attempting to make an invalid move on a finished game
    # Should raise GameOverError before even checking validity
    try:
        game.move(7, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Test that on an IN_PROGRESS game, out of bounds raises InvalidMoveError
    new_game = CaroGame()
    try:
        new_game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        new_game.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        new_game.move(0, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        new_game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Test occupied cell raises InvalidMoveError
    try:
        new_game.move(7, 5)  # First move
        new_game.move(7, 5)  # Second move on same spot
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - should win
    ]
    
    # Play all moves except last one
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        
        # All moves before ninth should keep game in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Now make the ninth move
    last_row, last_col = moves[8]
    game.move(last_row, last_col)
    
    # Final move should result in win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify that the last move is recorded in history
    history = game.history()
    assert len(history) == 9
    assert history[-1] == Move(row=last_row, col=last_col, player=Player.X)


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    original_game = CaroGame()
    
    # Play a few moves to make it interesting
    moves = [
        (7, 5),  # X
        (7, 6),  # O
    ]
    
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify the board is not empty and we're in progress
    board = original_game.board()
    assert board[7][5] == Player.X
    assert board[7][6] == Player.O
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O
    
    # Reset and verify state is clean
    original_game.reset()
    
    board = original_game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.X
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    
    # Play a fresh game after reset
    original_game.move(7, 7)
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O
    assert original_game.history()[0] == Move(row=7, col=7, player=Player.X)