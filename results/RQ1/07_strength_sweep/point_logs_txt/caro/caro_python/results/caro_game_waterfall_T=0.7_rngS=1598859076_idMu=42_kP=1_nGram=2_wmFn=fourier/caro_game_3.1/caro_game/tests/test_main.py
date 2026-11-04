"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level testing. It ensures that:
- The runtime wiring works correctly
- The canonical nine-move sequence results in a win
- Validation precedence is properly enforced
- Reset behavior correctly restores initial state
- Error conditions are handled appropriately
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Verify that Main.run_demo() executes correctly and returns expected final state."""
    # Run the demo to get the final game state
    final_game = run_demo()
    
    # Verify the game has ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    
    # Verify board reflects the winning position
    board_state = final_game.board()
    # Check that the winning row (7) has 5 consecutive X's from column 1 to 5
    expected_x_positions = [(7, i) for i in range(1, 6)]
    for row, col in expected_x_positions:
        assert board_state[row][col] == Player.X


def test_validation_precedence() -> None:
    """Verify validation order: GameOverError before any other validations."""
    game = CaroGame()
    
    # Make moves to get to a win state
    moves = [(7, 5), (7, 6), (7, 4), (7, 7), (7, 3), (7, 8), (7, 2), (7, 9), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Now the game should be over (X won)
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the position is valid and empty, it should still raise GameOverError
    # First, make sure position (0, 0) is indeed empty
    board_state = game.board()
    assert board_state[0][0] is None
    
    # But still raising GameOverError because game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_validation() -> None:
    """Verify InvalidMoveError for out-of-bounds and occupied positions in IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index) - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond size) - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Board is 15x15, valid indices are 0-14
    
    # Make a valid first move (0, 0)
    game.move(0, 0)
    
    # Now try to make a move on the same position - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Make a second valid move (0, 1)
    game.move(0, 1)
    
    # Make another valid move on a previously empty space (1, 0)
    game.move(1, 0)
    
    # Try out-of-bounds again - should raise InvalidMoveError even after valid moves
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column 15 out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence leads to X winning on the ninth move."""
    game = CaroGame()
    
    # Define the sequence step-by-step to track the state
    moves: List[tuple[int, int]] = [
        (7, 5),  # X first
        (7, 6),  # O second  
        (7, 4),  # X third
        (7, 7),  # O fourth
        (7, 3),  # X fifth
        (7, 8),  # O sixth
        (7, 2),  # X seventh
        (7, 9),  # O eighth
        (7, 1),  # X ninth - creates horizontal win
    ]
    
    # Check the state before each move and verify no win yet
    win_moves = [False, False, False, False, False, False, False, False, True]  # Whether win occurs at that move
    
    for i, (row, col) in enumerate(moves):
        # Before the last move, there should be no win
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            # Make move and verify no win yet
            game.move(row, col)
            assert game.status() == Status.IN_PROGRESS
        else:
            # For the last move (ninth), we expect a win
            game.move(row, col)
            assert game.status() == Status.X_WON
    
    # Verify all moves were recorded
    assert len(game.history()) == 9
    
    # Verify all moves match expectations
    expected_history = [
        Move(7, 5, Player.X),
        Move(7, 6, Player.O),
        Move(7, 4, Player.X),
        Move(7, 7, Player.O),
        Move(7, 3, Player.X),
        Move(7, 8, Player.O),
        Move(7, 2, Player.X),
        Move(7, 9, Player.O),
        Move(7, 1, Player.X)
    ]
    actual_history = game.history()
    for i, (expected, actual) in enumerate(zip(expected_history, actual_history)):
        assert actual.row == expected.row
        assert actual.col == expected.col
        assert actual.player == expected.player


def test_reset_behavior() -> None:
    """Verify reset restores clean initial state."""
    # Setup: create a game, make some moves to put it into a non-initial state
    game = CaroGame(first_player=Player.O)
    moves = [(7, 5), (7, 6), (7, 4), (7, 7), (7, 3)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) > 0
    board_state_before = game.board()
    
    # Reset game
    game.reset()
    
    # After reset:
    # - Board should be empty
    board_state_after = game.board()
    for row in board_state_after:
        for cell in row:
            assert cell is None
    
    # - History should be empty
    assert len(game.history()) == 0
    
    # - Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # - Winner should be None
    assert game.winner() is None
    
    # - Current player should be first player (O)
    assert game.current_player() == Player.O
    
    # - Board size and other attributes should remain the same
    assert game._board.size == 15  # Default size
    
    # Make sure we can make a move after reset
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1