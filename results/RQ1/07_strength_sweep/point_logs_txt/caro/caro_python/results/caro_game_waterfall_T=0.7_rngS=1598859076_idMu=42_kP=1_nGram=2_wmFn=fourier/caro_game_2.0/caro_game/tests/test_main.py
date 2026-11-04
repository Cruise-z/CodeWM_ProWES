"""Automated tests for the Caro game implementation focusing on runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that Main.run_demo() executes the canonical sequence correctly and ends with X_WON."""
    final_game = run_demo()
    
    # Verify the game has ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2

    # Verify the printed status matches expected outcome
    print_status = f"Status: {final_game.status().value}"
    assert print_status == "Status: X_WON"


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()  # This should end with X winning
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_moves_during_progress() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    game = CaroGame()
    
    # Define the canonical moves
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Should result in win for X
    ]
    
    # Play first eight moves; game should remain in progress
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        if i < 7:  # After 7 moves, game should still be in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should cause X to win
    game.move(*moves[-1])
    
    # Verify that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset() properly restores the game to initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    # Play some moves to change the state
    original_game.move(7, 7)
    original_game.move(7, 6)
    
    # Save the state before reset
    board_before = original_game.board()
    history_before = original_game.history()
    status_before = original_game.status()
    current_player_before = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Check that board is empty
    board_after = original_game.board()
    for row in board_after:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(original_game.history()) == 0
    
    # Check that status is back to IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert original_game.winner() is None
    
    # Check that current player is reset to first player
    assert original_game.current_player() == Player.O
    
    # Check that board size is preserved
    assert len(board_after) == 15
    assert len(board_after[0]) == 15