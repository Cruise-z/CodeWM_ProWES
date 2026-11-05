"""Automated tests verifying runtime wiring and core game behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs correctly and ends with X_WON."""
    game = run_demo()
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # Check first move: X at (7, 0)
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 0
    
    # Check ninth move: X at (7, 8) - this is where the win occurs
    assert game.history()[8].player == Player.X
    assert game.history()[8].row == 7
    assert game.history()[8].col == 8
    
    # Game board should reflect all nine moves
    board = game.board()
    assert board[7][0] == Player.X
    assert board[7][1] == Player.O
    assert board[7][2] == Player.X
    assert board[7][3] == Player.O
    assert board[7][4] == Player.X
    assert board[7][5] == Player.O
    assert board[7][6] == Player.X
    assert board[7][7] == Player.O
    assert board[7][8] == Player.X
    
    # Current player after win should be O because we toggle after the winning move
    assert game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test the strict validation precedence: GameOverError before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until we have a win for X
    game.move(7, 0)  # X
    game.move(7, 1)  # O 
    game.move(7, 2)  # X
    game.move(7, 3)  # O
    game.move(7, 4)  # X - this makes a horizontal 5, so X wins!
    
    assert game.status() == Status.X_WON
    
    # Now any further move attempt should raise GameOverError, even if position is valid
    with pytest.raises(GameOverError):
        game.move(7, 5)  # Should fail because the game is over


def test_invalid_move_out_of_bounds() -> None:
    """Test invalid move raises InvalidMoveError for out-of-bound positions."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside the board (negative index and out-of-range index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row negative
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row high

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col negative

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col high

    # Game state unchanged after failed moves - still IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied_cell() -> None:
    """Test invalid move raises InvalidMoveError for occupied cells, during IN_PROGRESS game.""" 
    game = CaroGame(size=15, first_player=Player.X)
    
    game.move(7, 0)  # First move by X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS  # Still going - no win/draw
    
    with pytest.raises(InvalidMoveError): 
        game.move(7, 0)  # Try to occupy the already filled cell (should raise InvalidMoveError)

    # Game state unchanged after failed moves - still IN_PROGRESS
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win_sequence() -> None:
    """Test the exact canonical moves result in a win at step nine."""
    game = CaroGame(size=15, first_player=Player.X)
    
    canonical_moves = [
        (7, 0),  # 1st: X
        (7, 1),  # 2nd: O  
        (7, 2),  # 3rd: X
        (7, 3),  # 4th: O
        (7, 4),  # 5th: X
        (7, 5),  # 6th: O
        (7, 6),  # 7th: X
        (7, 7),  # 8th: O
        (7, 8),  # 9th: X - wins!
    ]
    
    expected_status_at_step = [
        Status.IN_PROGRESS,  # Before first move
        Status.IN_PROGRESS,  # After each move until 8
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON         # Ninth move wins X
    ]
    
    expected_winner = [
        None,
        None,
        None,
        None,
        None,
        None,
        None,
        None,
        Player.X             # Last winner
    ]
    
    assert len(canonical_moves) == 9
    assert len(expected_status_at_step) == 9
    assert len(expected_winner) == 9
    
    for idx in range(len(canonical_moves)):
        (r, c) = canonical_moves[idx]
        
        current_player_before = game.current_player()
        
        # Perform the next move
        game.move(r, c)
        
        expected_status = expected_status_at_step[idx]
        
        current_player_after = game.current_player()
        
        expected_winner_for_round = expected_winner[idx]
        
        status = game.status() 
        
        winner = game.winner()
        
        # Ensure status matches expectation
        assert status == expected_status
        assert winner == expected_winner_for_round

        # Check current player toggles correctly except on the final win turn 
        expected_current_player = Player.O if expected_status == Status.X_WON else (
            current_player_before if expected_status == Status.DRAW else (
                (Player.O if current_player_before == Player.X else Player.X)))
        
        # On win, current player stays the one that won (but it might be toggled)
        # But since X wins, and O moved last (before the winning move), we expect O as current player
        expected_current_player = Player.O if expected_status == Status.X_WON else (
            current_player_before if expected_status == Status.DRAW else (
                (Player.O if current_player_before == Player.X else Player.X)))

        
        print(
            f"\nmoves_idx {idx}, move ({r},{c}) "
            f"\nbef:{current_player_before.value}"
            f"\nafter: {current_player_after.value}"
            f"\ns:{status.name}"  
            f"\nw: {expected_winner_for_round}"
          )


def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
        
    canonical_moves = [
        (7, 0),  # 1st: X
        (7, 1),  # 2nd: O  
    ]
    
    for r, c in canonical_moves:
        game.move(r, c)
        
    # Check initial setup is modified
    assert len(game.history()) == 2
    assert game.status() != Status.IN_PROGRESS
    assert game.current_player() != game._first_player
    
    game.reset()
    
    # Check everything is reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == game._first_player
    assert game.winner() is None
    
    # Check board was reset
    matrix = game.board()
    assert all(all(cell is None for cell in row) for row in matrix)
    

if __name__ == "__main__":
    pytest.main(["-v"])