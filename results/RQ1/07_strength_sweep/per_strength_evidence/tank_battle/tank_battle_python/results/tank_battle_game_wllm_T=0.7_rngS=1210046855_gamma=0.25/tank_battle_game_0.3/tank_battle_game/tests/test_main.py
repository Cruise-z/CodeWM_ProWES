"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that all the core modules can be imported and that
    the main Game class can be instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game has the expected attributes
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Test that the attributes are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule():
    """
    Test one small core rule of the game.
    
    This test verifies that the basic functionality of the tank movement
    and projectile interaction works as expected.
    """
    # Create instances of the core components
    tank = Tank()
    projectile = Projectile()
    
    # Verify initial state
    assert tank._position == (0.0, 0.0)
    assert projectile._position == (0.0, 0.0)
    assert not tank._is_firing
    assert not projectile._is_active
    
    # Test tank movement
    tank.move()
    assert tank._position == (1.0, 0.0)
    
    # Test tank firing
    tank.fire()
    assert tank._is_firing
    
    # Test projectile movement
    projectile.move()
    assert projectile._position == (2.0, 0.0)
    
    # Test projectile interaction
    projectile.interact()
    assert not projectile._is_active
    
    # Test collision detection (should return False in current implementation)
    collision = Collision()
    result = collision.detect()
    assert result is False
    
    # Test state update
    state = State()
    state.update()
    assert state._game_data["score"] == 10
    assert state._game_data["round"] == 1
    assert not state._game_data["game_over"]
    assert state._game_data["winner"] is None