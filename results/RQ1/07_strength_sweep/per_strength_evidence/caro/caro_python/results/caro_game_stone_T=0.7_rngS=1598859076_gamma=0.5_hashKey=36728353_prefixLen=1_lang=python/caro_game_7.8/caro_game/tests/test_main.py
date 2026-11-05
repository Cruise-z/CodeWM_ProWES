"""Tests for the Caro game demo and core functionality.

These tests validate:
1. The runtime wiring and demo execution
2. Core rule/engine behaviors including validation precedence
3. The canonical nine-move horizontal win
4. Reset behavior
5. Error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_demo_execution() -> None:
    """Test that the demo runs and ends with X_WON status after nine moves."""
    game = run_demo()
    
    # Verify final state
    assert game.status() == Status.X_WON
    # Verify that the board shows a horizontal win for X
    board = game.board()
    for col in range(5):  # First 5 cols in first row should be X
        assert board[0][col] == Player.X
    for col in range(5, 15):  # Remainder of cols in first row should be None
        assert board[0][col] is None


def test_validation_precedence_game_over_error_before_checks() -> None:
    """Test that GameOverError is raised immediately if game is not in progress,
       regardless of other conditions.
    """
    game = CaroGame()
    
    # Complete the game with a win
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Game is now over, trying any move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 0)


def test_validation_precedence_invalid_moves_out_of_bounds() -> None:
    """Test InvalidMoveError is correctly raised for out of bounds moves
       during an IN_PROGRESS game.
    """
    game = CaroGame()
    
    # Test negative coordinates
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test too high coordinates
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test normal in bounds moves should succeed
    try:
        game.move(7, 7)
    except InvalidMoveError:
        pytest.fail("Valid position should not raise InvalidMoveError")
    

def test_validation_precedence_invalid_moves_occupied() -> None:
    """Test InvalidMoveError is correctly raised for occupied positions
       during an IN_PROGRESS game.
    """
    game = CaroGame()
    
    # Occupy first position
    game.move(7, 7)
    
    # Attempt to place another stone in occupied position
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify that game remains in progress and state unchanged
    assert game.status() == Status.IN_PROGRESS
    board = game.board()
    assert board[7][7] == Player.X


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the precise canonical sequence results in win on ninth move."""
    moves = [
        (0, 0),
        (0, 1),
        (0, 2),
        (0, 3),  # After 4 moves, not a winning move yet
        (0, 4),  # Still not a winning move
        (1, 0),
        (1, 1),
        (1, 2),
        (1, 3),  # After 9 moves, horizontal win for first row
    ]
    
    game = CaroGame()
   
    for i, (r, c) in enumerate(moves[:-1]):
        game.move(r, c)
        if i == 3:  # After 4th move, status must still be in progress
            assert game.status() == Status.IN_PROGRESS
        elif i == 4:  # After 5th move, still in progress
            assert game.status() == Status.IN_PROGRESS
   
   # Ninth and final move triggers win
    game.move(1, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    moves = [(0, 0),(0, 1),(0, 3),(0, 4)]
    for r, c in moves:
        original_game.move(r, c)
    
    original_history_length = len(original_game.history())
    original_board = [[cell for cell in row] for row in original_game.board()];
    
    original_game.reset()  # Reset should clear board/histor, restore initial state
    
    # Verify the board is completely cleared
    board = [[cell for cell in row] for row in original_game.board()];
    for y in range(15):
        for x in range(15):
            assert board[y][x] is None
    
    # Verify that the board content matches the empty state
    for y in range(15):
        for x in range(15):
            assert original_board[y][x] is None
    
    # Verify that the history is wiped
    assert len(original_game.history()) == 0
    # Verify that the current player is first_player set at game construction
    assert original_game.current_player() == Player.O
    # Verify that the status is set correctly
    assert original_game.status() == Status.IN_PROGRESS
    # Verify that the winner is None
    assert original_game.winner() is None