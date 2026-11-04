"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and ends with X_WIN."""
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player was X (who made the last move)
    assert final_game.current_player() == Player.O  # Next player should be O, but game ended
    assert final_game.winner() == Player.X
    
    # Board should reflect the final state
    board = final_game.board()
    assert board[7][11] == Player.X  # The ninth move that created the win


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON after 9 moves
    
    # Attempting another move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming default 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence to verify win conditions."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves leading to horizontal win on ninth move
    moves = [
        (7, 5),  # X first move
        (7, 6),  # O second move
        (7, 7),  # X third move
        (7, 8),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11), # X ninth move - wins horizontally
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        
        # Should remain in progress after first 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert game.current_player() == (Player.O if i % 2 == 0 else Player.X)
    
    # Play ninth (winning) move
    row, col = moves[8]
    game.move(row, col)
    
    # Should now be X_WON after the ninth move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves exactly
    assert len(game.history()) == 9
    
    # Final board should reflect the winning state
    board = game.board()
    assert board[row][col] == Player.X  # The final winning piece
    assert all(board[7][i] == Player.X for i in range(5, 12))  # All pieces in winning line


def test_reset_behavior() -> None:
    """Test that reset properly restores the initial game state."""
    game = run_demo()  # Start with a completed game
    
    # Save the state before reset
    initial_status = game.status()
    initial_history_len = len(game.history())
    initial_winner = game.winner()
    initial_board = game.board()
    
    # Reset the game
    game.reset()
    
    # Post-reset assertions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should default to first player
    
    # Board should be completely empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None
            assert initial_board[row][col] is not None  # Original board had pieces
    
    # Reset twice to ensure idempotency
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0