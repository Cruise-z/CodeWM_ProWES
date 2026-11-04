"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
import os

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that all the core modules can be imported and instantiated
    without any issues, verifying the basic runtime setup.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule():
    """
    Test one small core rule of the game.
    
    This test verifies that the game state updates correctly by checking
    that the update method modifies the state as expected.
    """
    # Create a state object
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Update the state
    state.update()
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify that the round number increased
    assert updated_state["round"] == initial_state["round"] + 1
    
    # Verify that the score increased
    assert updated_state["score"] == initial_state["score"] + 1
    
    # Verify that the game is not over yet (since round is 2, not > 10)
    assert not updated_state["game_over"]
    
    # Verify that the winner is still None
    assert updated_state["winner"] is None