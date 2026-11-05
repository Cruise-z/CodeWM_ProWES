"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the game is no longer in progress
    assert final_game.status() != Status.IN_PROGRESS
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move to put us in progress
    game.move(7, 5)
    
    # Try to make another move - this should work
    game.move(7, 6)
    
    # Now, try to make a move when game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)
    
    # Reset the game to test further validation
    game.reset()
    
    # Try out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try move outside board bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # 15 is out of bounds for 15x15 board
        
    # Try move on occupied cell - should raise InvalidMoveError
    game.move(7, 5)
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Make moves 1 through 8
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O
    ]
    
    # Make first 8 moves, ensuring no wins occur
    for row, col in moves:
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move - should result in a win for X
    game.move(7, 12)  # X - completes the five-in-a-row
    
    # Verify the win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the move history has all 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was indeed the winning move
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 12
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that the reset method properly restores the game to its initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Make several moves to change the game state
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    
    # Store original state
    original_board = game.board()
    original_current_player = game.current_player()
    original_status = game.status()
    
    # Reset the game
    game.reset()
    
    # Verify the board is reset to empty state
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Verify the history is cleared
    assert len(game.history()) == 0
    
    # Verify the status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify the winner is reset to None
    assert game.winner() is None
    
    # Verify the current player is reset to first player
    assert game.current_player() == Player.O
    
    # Verify the first player is preserved
    assert game._first_player == Player.O


def test_final_game_state():
    """Test that the final game state matches expectations from run_demo."""
    final_game = run_demo()
    
    # Should have exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Should be won by X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # The board should show the final state
    board_state = final_game.board()
    
    # Verify some key positions from our canonical moves
    # X at (7,5), (7,7), (7,9), (7,11), (7,12)
    # O at (7,6), (7,8), (7,10), (7,4)
    assert board_state[7][5] == Player.X
    assert board_state[7][6] == Player.O
    assert board_state[7][7] == Player.X
    assert board_state[7][8] == Player.O
    assert board_state[7][9] == Player.X
    assert board_state[7][10] == Player.O
    assert board_state[7][11] == Player.X
    assert board_state[7][4] == Player.O
    assert board_state[7][12] == Player.X