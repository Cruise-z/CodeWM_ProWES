"""Automated tests verifying the runtime wiring and core behaviors of the Caro game.

This file tests the canonical nine-move sequence, validation precedence,
reset behavior, and error paths as specified in the design documentation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the runtime demo executes correctly and results in X_WIN."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON after 9 moves
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (row too high)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test out-of-bounds move (column too high)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test out-of-bounds move (negative row)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (negative column)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Make a valid move to put a stone on the board
    game.move(0, 0)  # X plays at (0, 0)
    
    # Now try to play at the same position again (should be occupied)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence creates a horizontal win on ninth move."""
    game = CaroGame()
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 0),  # X plays at (7, 0)
        (7, 1),  # O plays at (7, 1)
        (7, 2),  # X plays at (7, 2)
        (7, 3),  # O plays at (7, 3)
        (7, 4),  # X plays at (7, 4)
        (7, 5),  # O plays at (7, 5)
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 8),  # X plays at (7, 8) - wins here
    ]
    
    # Play first 8 moves without any wins
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After each move, game should be in progress
        assert game.status() == Status.IN_PROGRESS
        # Current player should be alternating correctly
        if i % 2 == 0:  # X's turn
            assert game.current_player() == Player.X
        else:  # O's turn
            assert game.current_player() == Player.O
    
    # Make the ninth (winning) move
    game.move(7, 8)  # X wins
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9
    
    # Board should reflect the final state
    board_snapshot = game.board()
    assert board_snapshot[7][8] == Player.X  # X won at (7,8)
    assert board_snapshot[7][7] == Player.O  # O at (7,7)
    assert board_snapshot[7][6] == Player.X  # X at (7,6)
    assert board_snapshot[7][5] == Player.O  # O at (7,5)
    assert board_snapshot[7][4] == Player.X  # X at (7,4)
    assert board_snapshot[7][3] == Player.O  # O at (7,3)
    assert board_snapshot[7][2] == Player.X  # X at (7,2)
    assert board_snapshot[7][1] == Player.O  # O at (7,1)
    assert board_snapshot[7][0] == Player.X  # X at (7,0)


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = run_demo()  # Start with a completed game
    
    # Reset the game
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player (X by default)
    assert game.current_player() == Player.X
    
    # Board size should be preserved
    assert len(board_snapshot) == 15  # Default size
    assert len(board_snapshot[0]) == 15  # Default size