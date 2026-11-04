"""
Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and validates one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os
from unittest.mock import patch

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the main components can be imported and instantiated correctly.
    
    This test verifies the basic runtime wiring by ensuring all core components
    can be imported and created without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that components can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify basic attributes are set correctly
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify default tank properties
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.direction == 0.0
    assert tank.speed == 5.0
    assert tank.rotation_speed == 3.0
    
    # Verify default projectile properties
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.direction == 0.0
    assert projectile.speed == 10.0
    assert projectile.active is True
    
    # Verify default collision properties
    assert collision.collision_distance == 20.0
    
    # Verify default state properties
    assert state.score == 0
    assert state.game_over is False
    assert state.winner is None


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test focuses on the collision detection functionality as a core rule.
    """
    # Create test objects
    tank = Tank(x=100.0, y=100.0)
    projectile = Projectile(x=115.0, y=100.0)  # Within collision distance
    
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect_tank_projectile(tank, projectile)
    assert result is True
    
    # Test collision detection when objects are too far apart
    projectile_far = Projectile(x=200.0, y=100.0)  # Farther than collision distance
    result = collision.detect_tank_projectile(tank, projectile_far)
    assert result is False
    
    # Test boundary collision detection
    projectile_boundary = Projectile(x=-10.0, y=100.0)  # Out of bounds
    result = collision.detect_projectile_boundary(projectile_boundary)
    assert result is True
    
    # Test boundary collision detection (within bounds)
    projectile_within = Projectile(x=500.0, y=500.0)  # Within bounds
    result = collision.detect_projectile_boundary(projectile_within)
    assert result is False


def test_game_state_update():
    """
    Test the game state update functionality.
    
    This test ensures the state management works correctly with collision handling.
    """
    # Create test objects
    tank = Tank(x=100.0, y=100.0)
    projectile = Projectile(x=115.0, y=100.0)  # Within collision distance
    collision = Collision()
    state = State()
    
    # Test initial state
    assert state.score == 0
    assert state.game_over is False
    assert state.winner is None
    
    # Test collision handling
    collided_indices = state.handle_collisions(tank, [projectile], collision)
    assert len(collided_indices) == 1
    assert collided_indices[0] == 0
    assert projectile.active is False
    assert state.score == 1
    
    # Test projectile removal
    projectiles = [projectile]
    remaining_projectiles = state.remove_inactive_projectiles(projectiles)
    assert len(remaining_projectiles) == 0
    
    # Test boundary collision detection
    projectile_boundary = Projectile(x=-10.0, y=100.0)
    state.check_game_over(tank, [projectile_boundary], collision)
    assert state.game_over is True
    assert state.winner == "Tank"