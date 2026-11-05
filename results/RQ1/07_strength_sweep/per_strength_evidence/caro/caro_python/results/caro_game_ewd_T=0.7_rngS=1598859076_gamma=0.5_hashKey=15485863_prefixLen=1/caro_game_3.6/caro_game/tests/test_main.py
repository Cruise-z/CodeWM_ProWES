"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and ends in X_WIN."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is O (since X just won)
    assert final_game.current_player() == Player.O
    
    # Verify winner is Player.X
    assert final_game.winner() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a game that ended with X_WIN
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make an out-of-bounds move (beyond board limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move successfully
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence produces a win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that forms a horizontal line of 5 stones for X
    # The line will be completed starting at (7,0) going right to (7,4)
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
        (7, 4),  # X plays at (7, 4) - this should be the winning move
    ]
    
    # Play first 8 moves, verify no win after each
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Should remain in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Current player should be alternating between X and O
        # After even number of moves (8), X should be next (starting with X)
        # But since we've moved 8 times in the loop, we've moved 8 times total,
        # meaning X moved 5 times and O moved 3 times; so O's turn, so player should be O
        # Wait, let me re-count carefully:
        # Move 0: X played (7,0) 
        # Move 1: O played (8,0)
        # Move 2: X played (7,1)
        # Move 3: O played (8,1)
        # Move 4: X played (7,2)
        # Move 5: O played (8,2)
        # Move 6: X played (7,3)
        # Move 7: O played (8,3)
        # So after 7 moves (we're currently at the 7th move in the loop), O has made 4 moves, 
        # and X has made 4 moves, the next should be X's turn, so current_player should be Player.X
        # However the last assertion was checking for status IN_PROGRESS after each of the first 8 moves, 
        # and that means we are at the end of the loop, i.e., we've executed move 7 and are checking 
        # after we've done the last of the first 8.
        # Move 7 is O, so 7 moves total. X played 4 times and O played 4 times. 
        # Next move (8) would be X's turn. So right now current player should be Player.O. 
        # So that means the status is still IN_PROGRESS, and player is O, and winner still None.
        assert game.current_player() == Player.O
    
    # Now play the final ninth move that wins
    game.move(7, 4)
    assert game.status() == Status.X_WON  # Should win now
    assert game.winner() == Player.X
    assert game.current_player() == Player.O  # Still O since game ends


def test_reset_behavior() -> None:
    """Test that reset brings the game back to an initial clean state."""
    game = run_demo()  # Start and complete the canonical game
    
    # Reset the game to start fresh
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player (Player.X)
    assert game.current_player() == Player.X
    
    # Board size preserved
    assert len(board_state) == 15  # Default board size
    assert all(len(row) == 15 for row in board_state)


def test_no_side_effects_from_run_demo() -> None:
    """Ensure run_demo does not have unwanted side effects."""
    # Call run_demo multiple times and check that behavior is deterministic
    game1 = run_demo()
    game2 = run_demo()
    
    # Both should finish in the same way
    assert game1.status() == game2.status() == Status.X_WON
    assert game1.winner() == game2.winner() == Player.X
    assert len(game1.history()) == len(game2.history()) == 9