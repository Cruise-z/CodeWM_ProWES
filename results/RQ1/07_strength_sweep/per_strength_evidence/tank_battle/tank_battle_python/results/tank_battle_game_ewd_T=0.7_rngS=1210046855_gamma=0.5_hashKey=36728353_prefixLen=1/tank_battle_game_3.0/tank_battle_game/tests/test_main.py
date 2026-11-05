"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to enable imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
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


def test_core_collision_rule():
    """Test the basic collision detection rule."""
    # Create a tank and projectile at known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test collision detection when objects are far apart
    projectile_far = Projectile(position=(2.0, 0.0))
    result = collision.detect(tank, projectile_far)
    assert result is False


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that Tank has move and fire methods."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that Projectile has move and interact methods."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_state_update():
    """Test that State has an update method."""
    state = State()
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_collision_detection_signature():
    """Test that Collision.detect has the correct signature."""
    collision = Collision()
    assert hasattr(collision, 'detect')
    # We can't easily inspect the signature here, but we know it should accept
    # a Tank and a Projectile, and return a boolean. The actual implementation
    # is tested elsewhere, this just ensures the interface exists.
    assert callable(getattr(collision, 'detect'))