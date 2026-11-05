"""
Protocol test for the tank battle game.

This module contains the protocol-level test that verifies the basic
runtime wiring and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized successfully."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized successfully."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized successfully."""
    projectile = Projectile(0.0, 0.0, 0.0)
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized successfully."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized successfully."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_move_method_exists():
    """Test that the Tank class has a move method."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_can_fire_method_exists():
    """Test that the Tank class has a can_fire method."""
    tank = Tank()
    assert hasattr(tank, 'can_fire')
    assert callable(getattr(tank, 'can_fire'))


def test_tank_fire_method_exists():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_move_method_exists():
    """Test that the Projectile class has a move method."""
    projectile = Projectile(0.0, 0.0, 0.0)
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interact_method_exists():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile(0.0, 0.0, 0.0)
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detect_method_exists():
    """Test that the Collision class has a detect method."""
    collision = Collision()
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_update_method_exists():
    """Test that the State class has an update method."""
    state = State()
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating and running a game instance."""
    # This test ensures that all the components can be wired together
    # and that the basic structure works without throwing exceptions
    
    # Create all components
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify all components were created correctly
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Test that we can call methods on these objects without error
    tank.move()
    tank.can_fire()
    result = tank.fire()
    
    # Fire returns either a Projectile or None
    if result is not None:
        assert isinstance(result, Projectile)
    
    projectile.move()
    projectile.interact()
    
    # Test collision detection
    collision_result = collision.detect(projectile, tank)
    assert isinstance(collision_result, bool)
    
    # Test state updates
    state.update()
    state_data = state.get_state()
    assert isinstance(state_data, dict)
    assert "score" in state_data
    assert "round" in state_data
    assert "is_game_over" in state_data


def test_core_rule_simple_movement():
    """Test a small core rule: tank movement logic."""
    # Create a tank and test its movement
    tank = Tank()
    
    # Store initial position
    initial_x = tank.get_position()[0]
    initial_y = tank.get_position()[1]
    
    # Move the tank
    tank.move()
    
    # Check that position has changed (simple movement test)
    final_x, final_y = tank.get_position()
    
    # In our simple implementation, movement is always 1.0 in direction
    # So both x and y should increase by 1.0
    assert final_x > initial_x
    assert final_y > initial_y