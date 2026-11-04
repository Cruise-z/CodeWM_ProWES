"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game components can be imported and instantiated."""
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game components are properly initialized
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Test that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_collision_rule():
    """Test one small core rule: collision detection between tank and projectile."""
    # Create instances of components
    collision = Collision()
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.0))
    
    # Test collision detection when objects are close enough
    result = collision.detect(
        tank_position=tank._position,
        projectile_position=projectile._position,
        tank_radius=1.0,
        projectile_radius=0.5
    )
    
    # Expected: collision should be detected since distance is 0.5
    # and sum of radii is 1.5, so 0.5^2 = 0.25 <= 1.5^2 = 2.25
    assert result is True
    
    # Test collision detection when objects are far apart
    projectile_far = Projectile(position=(2.0, 0.0))
    result_far = collision.detect(
        tank_position=tank._position,
        projectile_position=projectile_far._position,
        tank_radius=1.0,
        projectile_radius=0.5
    )
    
    # Expected: no collision since distance is 2.0 > 1.5
    assert result_far is False