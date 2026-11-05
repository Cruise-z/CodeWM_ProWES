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
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all components can be imported and instantiated
    without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of Game class
    game = Game()
    assert game is not None
    assert isinstance(game, Game)
    
    # Test that game components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between two objects.
    
    This test verifies that the collision detection logic works correctly
    for the basic case of checking if two objects are colliding.
    """
    # Create a collision detector
    collision = Collision()
    
    # Test case 1: Objects that are close enough to collide
    pos1 = (0.0, 0.0)
    pos2 = (5.0, 0.0)
    result = collision.check_collision_between(pos1, pos2)
    assert result is True
    
    # Test case 2: Objects that are too far apart to collide
    pos3 = (0.0, 0.0)
    pos4 = (15.0, 0.0)
    result = collision.check_collision_between(pos3, pos4)
    assert result is False
    
    # Test case 3: Objects that are exactly at the collision threshold
    pos5 = (0.0, 0.0)
    pos6 = (10.0, 0.0)
    result = collision.check_collision_between(pos5, pos6)
    assert result is False  # Since threshold is 10.0, they should not collide


def test_game_run_method_exists():
    """
    Test that the Game class has a run method.
    
    This test ensures that the main game loop method exists and can be called.
    """
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_state_initialization():
    """
    Test that the State class initializes with correct default values.
    
    This test verifies that the game state is properly initialized
    with expected default values.
    """
    state = State()
    
    # Check initial state values
    assert state.score == 0
    assert state.health == 100
    assert state.game_over is False
    assert state.winner == ""


def test_tank_initialization():
    """
    Test that the Tank class initializes with correct default values.
    
    This test verifies that the tank is properly initialized
    with expected default values.
    """
    tank = Tank()
    
    # Check initial tank values
    assert tank.position_x == 0.0
    assert tank.position_y == 0.0
    assert tank.direction == 0.0


def test_projectile_initialization():
    """
    Test that the Projectile class initializes with correct default values.
    
    This test verifies that the projectile is properly initialized
    with expected default values.
    """
    projectile = Projectile()
    
    # Check initial projectile values
    assert projectile.position_x == 0.0
    assert projectile.position_y == 0.0
    assert projectile.direction == 0.0
    assert projectile.speed == 5.0