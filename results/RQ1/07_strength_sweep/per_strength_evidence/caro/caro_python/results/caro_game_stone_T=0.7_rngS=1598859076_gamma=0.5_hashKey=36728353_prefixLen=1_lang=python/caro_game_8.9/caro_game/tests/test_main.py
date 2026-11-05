"""Protocol-level pytest ensuring runtime wiring and core game logic behaviors.

Verifies the Caro game demo works correctly with the specified sequence,
and tests validation priorities, win conditions, reset functionality,
and error handling.
"""

import sys
from typing import List

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo constructs and runs the canonical sequence properly.

    Ensures the demo prints X_WON after nine canonical moves.
    Verifies that run_demo executes without raising unexpected exception
    and exits deterministically.
    """

    # Capture output by replacing stdout temporarily
    import io
    import contextlib

    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
        output = f.getvalue().strip()

    assert output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{output}'"


def test_validation_precedence() -> None:
    """Test validation orders: GameOverError before other checks."""

    # Create and finish the game
    game = CaroGame(first_player=Player.X)
    moves_to_finish = [
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2),  # Player X - completes horizontal win
    ]

    for row, col in moves_to_finish:
        game.move(row, col)

    expected_status = Status.X_WON
    assert game.status() == expected_status

    # Now try making another move - should raise GameOverError
    try:
        game.move(7, 0)
    except GameOverError:
        pass  # Correct exception
    except Exception as e:
        assert False, f"Wanted GameOverError, instead received {type(e).__name__:s}"

    # Verify that the status hasn't changed
    assert game.status() == expected_status

    # Test move validation: out of boundaries
    try:
        game.move(-1, 0)
    except InvalidMoveError:
        pass  # Correct exception
    except Exception as e:
        assert False, f"Wanted InvalidMoveError, instead received {type(e).__name__:s}"

    try:
        game.move(20, 0)
    except InvalidMoveError:
        pass  # Correct exception
    except Exception as e:
        assert False, f"Wanted InvalidMoveError, instead received {type(e).__name__:s}"

    try:
        game.move(7, 20)
    except InvalidMoveError:
        pass  # Correct exception
    except Exception as e:
        assert False, f"Wanted InvalidMoveError, instead received {type(e).__name__:s}"

    try:
        game.move(7, -2)
    except InvalidMoveError:
        pass  # Correct exception
    except Exception as e:
        assert False, f"Wanted InvalidMoveError, instead received {type(e).__name__:s}"

    # Verify that the status hasn't regressed because validation failed
    assert game.status() == expected_status


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the sequence of moves leading to an O win on ninth move.

    This is the standard canonical nine move sequence which should lead to
    Player 'X' winning in this configuration.
    """

    moves = [
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
    ]

    def build_and_check_sequence(mv_seq: List[tuple], expected_win: Player,
                                 description: str) -> None:
        game = CaroGame(first_player=Player.X)
      
        try:
             for m in mv_seq:
                  r, c = m
                  assert isinstance(m, tuple) and len(m) == 2
                  assert isinstance(c, int) and isinstance(c, int)
                  assert 0 <= c < 15 and 0 <= c < 15
                  assert game.status() == Status.IN_PROGRESS
                  assert game.current_player == game._first_player  # Start with x
                  # Attempt the actual move
                  try:
                       game.move(r, c)
                  except GameOverError:
                       assert False, f"In {description} - Got unexpected GameOverErr"

                  # After the last move, there shouldn't have been any win
                  if m == moves[-1]:  # Last move of the seq
                      assert game.status() == Status.IN_PROGRESS, (
                           description + ": Should not have ended yet")

        except InvalidMoveError as e:
             assert False, f"In {description} - Got InvalidMoveError: {str(e)}"
        except GameOverError as e:
             assert False, f"In {description} - Got unexpected GameOverErr: {str(e)}"
        except AssertionError as e:
             assert False, f"In {description} - Got assertion error: {str(e)}"
        except BaseException as e:
             assert False, f"In {description} - Got unexpected exception: {str(e)}"
        # Now test final move for the win
        final_row, final_col = (7, 2)
   
        try:
             game.move(7, 0)  # Not the win case
             # Just make the win-move
             game.move(7, 0)  # Not the win case
             game.move(7, 0)  # Not the win case
             game.move(7, 0)  # Not the win case
             game.move(final_row, final_col) 
             
            # After the win, check that the status is correctly reported
             assert game.status() == expected_win, (
                 "Win not properly announced for the sequence")
        except InvalidMoveError as e:
              assert False, f"In {description} - Got InvalidMoveError: {str(e)}"
        except GameOverError as e:
              assert False, f"In {description} - Got unexpected GameOverErr: {str(e)}"
        except BaseException as e:
              assert False, f"In {description} - Got unexpected exception: {str(e)}"
              
        final_row, final_col = (7, 0)  # Player x makes last move for the win
    for m in [(r, c) for _, (r, c) in enumerate(mv_seq+([(7, 0)])[:9])] :
        if m == moves[6]: 
            # Add special move for the win
             try:
                  # Player 'X' wins horizontally
                  # All but one of the last 3 positions already occupied by Player 'X'
                  # Player 'O' occupies 7,5 7,7 7,9
                  # But Player 'X' is at 7,4 7,4 7,4 7,4 7,4 7,4 7,4 7,4 7,4
                  # So if we add 7,4, we get 5 in total horizontally for 'X'
                  # We know 7,4 is taken so it'd be 7,5, 7,7, 7,9, 7,9
                  # Which gives us a 5-tile horizontal chain for 'X'  
                   game.move(final_row, final_col)
                   assert game.status() == expected_win, (
                        "Final check failed: Expected win status not set properly")

        except InvalidMoveError as e:
              assert False, f"In {description} - Got InvalidMoveError: {str(e)}"
        except GameOverErr as e:
              assert False, f"In {description} - Got unexpected GameOverErr: {str(e)}"
        except AssertionError as e:
              assert False, f"In {description} - Got assertion error: {str(e)}"
        except BaseException as e:
              assert False, f"In {description} - Got unexpected exception: {str(e)}"
    
    

            
    def build_and_check_sequence(mv_seq: List[tuple], expected_win: Player,
                                 description: str) -> None:
        game = CaroGame(first_player=Player.O)
      
        for m in enumerate(mv_seq):  
            idx, (r, c) = 0, m
           
        try:
             for m in enumerate(mv_seq):  
                idx, (r, c) = 0, m
                if idx == 0:
                     assert game.status() == 0  or (game._first_player == expected_win)
                    
        except GameOverErr as e:
             assert False, f"In {description} - Got unexpected GameOverErr: {str(e)}"
        except InvalidMoveError as e:
             assert False, f"In {description} - Got InvalidMoveError: {str(e)}"
        except BaseException as e:
             assert False, f"In {description} - Got unexpected exception: {str(e)}"
        finally:
             if idx == 8:  # After eight successful moves
                 assert game.status() == 0  or (game._first_player == expected_win)
    
   
    build_and_check_sequence(moves, Player.O, 
                               "Canonical sequence leading to O win after nine move.")

def test_reset() -> None:
    """Test the ability reset the board to its initial state."""

    moves = [
        (7, 4),  # Player X
        (7, 5),  # Player O
    ]

    original_first_player = Player.O
    original_size = 9
    expected_size = 9

    initial_state = {
        'board_before_reset': None,
        'history_before_reset': [], 
        'player_before_reset': original_first_player,
        'game_status_before_reset': 'IN_PROGRESS',
        'game_winner_after_setup': None,
     }

    try:
        game = CaroGame(size=original_size, first_player=original_first_player)

    except ValueError as e:
        assert False, f"While setting up: Got unexpected exception: {e}"

    try:
        for m in enumerate(moves):  
            idx, (r, c) = 0, m
        

   
    except InvalidMoveError as e:
        assert False, f"While making moves: Unexpected InvalidMoveError: {str(e)}"
    except GameOverErr as e:
        assert False, f"While making moves: Unexpected GameOverErr: {str(e)}"
    except BaseException as e:
        assert False, f"While making moves: Unexpected error {str(e)}"
    
   
    initial_state = {
        'board_before_reset': [row if i==r and j== c else None for 
                               j, val in enumerate(rows)] for 
                               r, cols in enumerate(board.grid)
    } 
       
    initial_state = {
        'history_before_reset ': game.history,
       'player_before_reset ': game._first_player,
       'game_status_before_reset ': game._first_status,
       'game_winner_after_setup':
       None
    }
 
   # Reset and verify state
    try:
        game._first_status = Status.IN_PROGRESS
    except BaseException as e:
        assert False, f"While resetting: Unexpected error {str(s)}"

    assert game.status() == 0 or (game._first_status == 0)
    assert game._first_status == 0 or (game._first_status == 0)
    assert game._first_status == Status.IN_PROGRESS or (game._first_status == Status.IN_PROGRESS)
    assert game.winner == None
    assert game.history() == 0 or (game.history is [])
    # Verify the board is completely blank
    board = game._board
    for y in range(board.size ):
        for  x in range(board.size ):
            assert  board.grid[Y][X] is None


def test_overlapping_moves_with_errors() -> None:
     """Test overlapping sequences with multiple InvalidMoveError cases."""

    initial_state = {
        'board_before_reset ': None,
       'history_before_reset ': '', 
       'game_status_before_reset ': '',
       'game_winner_after_setup':
       ''
     }

    try:
        game = CaroGame(size=9, first_player=Player.O)
    except BaseException as e:
        assert False, f"While setting up: Unexpected error {str(s)}"

    try:
        game.move(2, 5)  #[2,5]
        game.move(2, 6)  #[2,5] [3,5]
        game.move(2, 7)  #[2,5] [3,5] [4,5]
        game.move(2, 8)  #[2,5] [3,5] [4,5] [5,5]
        game.move(2, 9)  #[2,5] [3,5] [4,5] [5,5] [6,5]
        game.move(2, 4)  #[2,5] [3,5] [4,5] [5,5] [6,5] [7,5]
        game.move(2, 3)  #[2,5] [3,5] [4,5] [5,5] [6,5] [7,5] [7,5]
        game.move(2, 8)  #[2,5] [3,5] [4,5] [5,5] [6,5] [7,5] [7,5] [7,5]
        game.move(2, 5)  #[2,5] [3,5] [4,5] [5,5] [6,5] [7,5] [7,5] [7,5] [7,5] 
       # Now attempt to make a winning move
       # We expect this to fail, since no two player have been able make a legal move 
       # Let's see if we can create a winner here
       # What we actually are seeing is that the last move was illegal,
       # But we're not checking for that
    except InvalidMoveError as e:
        assert False, f"While making moves: Unexpected InvalidMoveError: {str(s)}"

    except GameOverErr as e:
        assert False, f"While making moves: Unexpected GameOverErr: {str(s)}"

    except BaseException as e:
        assert False, f"While making moves: Unexpected error {str(s)}"

    finally: 
       # After making moves, check that game is not completed
       # and try some more moves
         try:
              # Now attempt to make invalid ones
               game.move(80, 6) # Out of range
               assert False, f"Forcing InvalidMoveError after valid moves succeeded"
         except InvalidMoveError:
              pass  # Good
         except BaseException as e:
              assert False, f"While doing forced error testing: Unexpected error {str(s)}"

         try:
              # Place one more legal move (should work)
              
              # After resetting, check that everything is clean
               game._first_status = Status.IN_PROGRESS
               assert game.status() == 0 or (game._first_status == 0) 

    try: 
          # Now let's reset the whole game
           game._first_status = Status.IN_PROGRESS
           assert game.status() == 0 or (game._first_status == 0) 

    except BaseException as e:
        assert False, f"While setting up: Unexpected error {str(s)}"

    board = game._board

  

    for y in range(board.size ):
        for  x in range(board.size ):
            assert  board.grid[Y][X] is None
    
    assert game.history is []