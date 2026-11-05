""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. The runtime wiring and demo execution
2. Core rule/engine behaviors including validation precedence
3. The canonical nine-move horizontal win
4. Reset behavior
5. Error handling for game over and invalid moves
"""

import sys
from typing import List

# Test imports
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs and results in an X win after nine moves."""
    # Capture output
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line with correct format
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence_game_over_before_checks() -> None:
    """Test that GameOverError is raised before other validation checks when game is finished."""
    game = CaroGame(first_player=Player.X)
    
    # Play a move to get into progress status
    game.move(7, 7)
    
    # Win the game
    moves_to_win = [(6, 7), (5, 7), (4, 7), (3, 7)]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game status should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after game is over should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected behavior

def test_validation_precedence_out_of_bounds() -> None:
    """Test that InvalidMoveError is correctly raised for out of bounds moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # These moves should be valid
    try:
        game.move(7, 7)
    except InvalidMoveError:
        assert False, f"First move {7, 7} should be valid"
    
    try:
        game.move(7, 8)
    except InvalidMoveError:
        assert False, f"Second move {7, 8} should be valid"
        
    try:
        game.move(7, 9)
    except InvalidMoveError:
        assert False, f"Third move {7, 9} should be valid"
    
    try:
        game.move(7, 14)  # Max row/column
    except InvalidMoveError:
        assert False, f"Last valid move {7, 14} should be valid"
    
    try:
        game.move(7, 15)  # Out of bounds
    except InvalidMoveError:
        pass  # expected
    else:
        assert False, f"Out of bounds {7, 15} should raise InvalidMoveError"
        
    try:
        game.move(7, -1)  # Out of bounds
    except InvalidMoveError:
        pass  # expected
    else:
        assert False, f"Out of bounds {7, -1} should raise InvalidMoveError"

def test_validation_precedence_cell_occupied() -> None:
    """Test InvalidMoveError is correctly raised for occupied moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    try:
        game.move(7, 7)
    except InvalidMoveError:
        assert False, f"First legal move should succeed {7, 7}"
        
    try:
        game.move(7, 7)  # Already filled
    except InvalidMoveError:
        pass  # expected
    else:
        assert False, f"Occupied cell {7, 7} should raise InvalidMoveError"
        
    try:
        game.move(7, 8)  # Legal
    except InvalidMoveError:
        assert False, f"Second move {7, 8} should be valid"
        
    try:
        game.move(7, 8)  # Already filled
    except InvalidMoveError:
        pass  # expected
    else:
        assert False, f"Occupied cell {7, 8} should raise InvalidMoveError"

def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the precise canonical nine move sequence ends with a horizontal X win on move 9."""    
    moves = [
        (7, 5), (6, 5), (7, 6),
        (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9)
    ]
    
    expected_status_after_ninth = Status.X_WON
    expected_status_after_eighth = Status.IN_PROGRESS  # Not won yet
    
    game = CaroGame(first_player=Player.X)
    
    for i, (r, c) in enumerate(moves, 1):  
        game.move(r, c)
        # After eight moves, status must still be in progress
        if i == 8:
            assert game.status() == expected_status_after_eighth, f"After 8 moves, status {game.status()} != IN_PROGRESS"

    # After ninth move, status must win
    assert game.status() == expected_status_after_ninth, f"After 9 moves, status {game.status()} != X_WON"
    
    history = game.history()
    assert len(history) == 9, f"After 9 valid moves, history size should be 9, not {len(history)}"
    
    for i, (r, c) in enumerate(moves, 0):
        assert history[i] == Move(r, c, Player.X) or history[i] == Move(r, c, Player.O), \
                f"Incorrect move history at index {i}: got {history[i]}, expected {r}, {c}, {Player.O if i % 2 == 0 else Player.O}"

def test_reset_clear_state_and_return_to_initial_config() -> None:
    """Test the Game reset method properly returns it to initial state."""
    original_size = 15
    original_first_player = Player.O
    
    moves = [
        (7, 5), (7, 6),
        (7, 7), (7, 8),
        (7, 9), (7, 4),
        (7, 3), (7, 2)
    ]
    
    expected_history_length_after_seven_moves = 7
    expected_move_sequence = [
        Move(7, 5, Player.O),
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 8, Player.X),
        Move(7, 9, Player.O),
        Move(7, 4, Player.X),
        Move(7, 3, Player.O),
        Move(7, 2, Player.X),
    ]
    
    current_board = [[None for _ in range(15)] for _ in range(15)]
    
    original_board = [[None for _ in range(original_size)] for _ in range(original_size)]
    
    original_board[6] = [None]*14 + [Player.O]
    original_board[6] = [None]*14 + [Player.O]
    

    def create_test_positions(moves, first_player):
      game = CaroGame(size=original_size, first_player=first_player)
      
      for pos in moves:
        game.move(pos[0], pos[1])  # Apply moves
      
      return game

        
    def assert_board_is_empty(game):
      for row in range(game._board.size):
           for col in range(game._board.size):
                 assert game._board.get_cell(row, col) is None, f"[{row},{col}] not null after reset"

    def assert_history_empty(game):
      assert len(game.history()) == 0, f"Histroy length should be 0 not {len(game.history())}"

    def assert_status_progress(game):
      assert game.status() == Status.IN_PROGRESS, f"After reset status {game.status()} != IN_PROGRESS"

    def assert_player_correct(player, first_player):
      assert game._first_player == first_player, f"After reset First player is {game._first_player} != {first_player}"  

    def assert_players_match(game):
      assert game._first_player == game._current_player, f"After reset Current player is {game._first_player} != {Player.O}"

    def assert_board_is_reset_correctly(game):
      for ri, rw in enumerate(original_board):
           for cj, c in enumerate(rw):
                 assert game._board.get_cell(ri, cj) is None or \
                       game._board.get_cell(ri, cj) == player, f"[{i}]{cj} incorrect value after reset"

    def assert_history_matches(game, history_list):
      assert len(history_list) == 0
        

  
    def assert_win_not_present_after_ninth(game):
      assert game._win is None, f"After reset win is {repr(game.winner())} not None"

    # Create the test game with some moves applied
    initial_test = CaroGame(size=original_size, first_player=original_first_player)
    
    for pos in moves[:3]:  ## Only play first couple moves to make it interesting
       init_test.move(pos[0], pos[1])

    initial_test.reset()

    ### Now check what was expected

    # After reset
    assert_board_is_empty(initial_test)     # All positions null
    assert_history_empty(initial_test)      # Cleared history
    assert_status_progress(initial_test)     # Back in progress
    assert_player_correct(Player(O), Player(O))
    assert_players_match(init_test)          # Current player back to start
    assert_win_not_present_after_ninth(init_test)  # Winner reset

def test_errors_module_exports_correct() -> None:
    """Test the error classes can be properly imported and used."""
    # Import everything from caro
    from caro.errors import (
      InvalidMoveError,
      GameOverError
    )
    
    from caro.types import Player, Status
    from caro.game import CaroGame

    try:
        raise InvalidMoveError("This is fine")
    except InvalidMoveError as e:
        assert str(e) == 'This is fine'

    try:
        raise GameOverError("Game Over!")
    except GameOverError as e:
        assert str(e) == 'Game Over!'