"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    
    # Test that we can create instances of all core classes
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert game.tank is not None
    assert game.projectile is None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that the tank has default properties
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.direction == 0.0
    assert tank.health == 100
    assert tank.ammo == 10
    
    # Verify that the projectile has correct initial properties
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.direction == 0.0
    assert projectile.speed == 5.0
    
    # Verify that the collision detector has default properties
    assert collision.collision_distance == 10.0
    
    # Verify that the state has default properties
    assert state.score == 0
    assert state.game_over is False
    assert state.winner is None


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between projectile and tank."""
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank()
    tank.x = 0.0
    tank.y = 0.0
    
    # Create a projectile at the same position (should collide)
    projectile = Projectile(0.0, 0.0, 0.0)
    
    # Test collision detection when objects are at the same position
    result = collision.detect(projectile, tank)
    assert result is True
    
    # Move the projectile away (should not collide)
    projectile.x = 15.0
    projectile.y = 15.0
    
    result = collision.detect(projectile, tank)
    assert result is False
    
    # Move the projectile close enough to collide
    projectile.x = 5.0
    projectile.y = 5.0
    
    result = collision.detect(projectile, tank)
    assert result is True
    
    # Test with projectile being None
    result = collision.detect(None, tank)
    assert result is False