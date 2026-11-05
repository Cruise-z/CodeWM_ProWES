"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    """Test that the main game components can be instantiated and wired together."""
    # Test that Game can be instantiated
    game = Game()
    
    # Test that Game has the expected components
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_core_collision_rule():
    """Test a small core rule: collision detection between tank and projectile."""
    # Create instances of Tank and Projectile
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 0.0))
    
    # Create Collision instance
    collision = Collision()
    
    # Test collision detection - should detect collision since distance is 1.0
    # and threshold is sqrt(2) ≈ 1.414
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test no collision - move projectile further away
    projectile_far = Projectile(position=(2.0, 0.0))
    result = collision.detect(tank, projectile_far)
    assert result is False


def test_game_run_method_exists():
    """Test that the Game.run() method exists and is callable."""
    game = Game()
    
    # Test that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test that Tank has movement and firing methods."""
    tank = Tank()
    
    # Test that tank has move method
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))
    
    # Test that tank has fire method
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that Projectile has movement and interaction methods."""
    projectile = Projectile()
    
    # Test that projectile has move method
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))
    
    # Test that projectile has interact method
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_state_update():
    """Test that State has update method."""
    state = State()
    
    # Test that state has update method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_main_function_returns_success_message():
    """Test that the main function returns the expected success message."""
    # Import main function
    from Main import main
    
    # Call main function and verify return value
    result = main()
    assert result == "Game started successfully"