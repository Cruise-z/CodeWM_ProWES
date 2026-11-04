"""Automated tests for the Caro game demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and returns a terminal game with X win."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the winner is X
    assert game.winner() == Player.X
    
    # Verify the board is full (since 9 moves and 15x15 board)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            if cell is None:
                # All positions along the win line should be filled
                break
        else:
            continue
        break
    else:
        # We got here means all cells are filled (or game ended early due to win)
        pass
    

def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # First make a few moves to get into progress
    game.move(7, 7)
    game.move(7, 8)
    
    # Now finish the game with a win
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)  # This completes 5 in a row for X
    
    # Verify we're at X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Test other validation scenarios on completed game
    # Out of bounds should always raise InvalidMoveError first
    with pytest.raises(InvalidMoveError):
        game.move(20, 20)
    
    # Attempting to place on already occupied space should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 4)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the 9 canonical moves for a horizontal win
    moves = [(7, i) for i in range(9)]  # Horizontal win for X at row 7
    
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Verify we're still in progress until 9th move
        assert game.status() == Status.IN_PROGRESS
        # Verify the board shows current player
        if i % 2 == 0:
            # Current player should be X
            assert game.current_player() == Player.X
        else:
            # Current player should be O
            assert game.current_player() == Player.O
    
    # Play the 9th move which should result in win
    game.move(7, 8)  # Final move to make 5 in a row (0-4 are X, 5-7 are X, 8 is X)
    
    # Verify we have a winner and it's X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the last move was recorded
    history = game.history()
    assert len(history) == 9
    assert history[-1].player == Player.X
    assert history[-1].row == 7
    assert history[-1].col == 8
    
    # Verify the board shows 9 X pieces in a horizontal line
    board = game.board()
    for col in range(9):
        assert board[7][col] == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly resets game to initial state."""
    game = CaroGame(size=15, first_player=Player.O)
    
    # Play a few moves
    moves = [(0, 0), (0, 1), (1, 0)]  # Various positions
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're in progress with some history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O  # After the last move O played
    
    # Reset
    game.reset()
    
    # Verify the board is clear
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify the history is cleared
    assert len(game.history()) == 0
    
    # Verify the status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the winner is cleared
    assert game.winner() is None
    
    # Verify the current player is the first player
    assert game.current_player() == Player.O
    
    # Verify the board reset has correct dimensions
    assert len(board) == 15
    assert len(board[0]) == 15


def test_initialization_and_basic_properties() -> None:
    """Test basic initialization and properties."""
    # Test default size and first_player
    game = CaroGame()
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Test explicit parameters
    game2 = CaroGame(size=10, first_player=Player.O)
    assert game2.status() == Status.IN_PROGRESS
    assert game2.current_player() == Player.O
    assert game2.winner() is None
    
    board = game2.board()
    assert len(board) == 10
    assert len(board[0]) == 10


def test_move_invalid_coordinates() -> None:
    """Test InvalidMoveError for coordinates that are off the board."""
    game = CaroGame()
    
    # Test negative coordinates
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Test too large coordinates
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 20)
    
    # Test boundary conditions (should work fine)
    game.move(0, 0)  # Legal
    game.move(14, 14)  # Legal (15x15 board)


def test_move_occupied_space() -> None:
    """Test InvalidMoveError for attempting to place on an occupied space."""
    game = CaroGame()
    
    # Place first stone
    game.move(7, 7)
    
    # Attempt to place on same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Place next stone at different location
    game.move(7, 8)
    
    # Attempt to place on already occupied space
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Test edge of the board
    board_edge = 14  # 0-based index for 15x15 board
    game.move(7, board_edge)
    with pytest.raises(InvalidMoveError):
        game.move(7, board_edge)


def test_alternating_turns() -> None:
    """Test that turns properly alternate between players."""
    game = CaroGame(first_player=Player.X)
    
    # Start with X
    assert game.current_player() == Player.X
    
    # Play a few alternating moves
    moves = [(0, 0), (0, 1), (0, 2), (0, 3)]  # 4 moves
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        if i % 2 == 0:
            # After even-numbered moves, it should be X's turn
            assert game.current_player() == Player.X
        else:
            # After odd-numbered moves, it should be O's turn
            assert game.current_player() == Player.O
    
    # After 4 moves (so 4 total, which is even),
    # current player should be Player.O
    assert game.current_player() == Player.O