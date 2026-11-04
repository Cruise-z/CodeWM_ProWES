"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can move successfully.
    
    This verifies one small core rule related to tank movement.
    """
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify that the tank moved correctly
    # Based on the implementation, it should move by 0.1 * distance in both x and y
    expected_x = initial_x + 2.0 * 0.1
    expected_y = initial_y + 2.0 * 0.1
    
    assert tank.x == expected_x
    assert tank.y == expected_y


def test_projectile_movement():
    """
    Test that the Projectile class can move successfully.
    
    This verifies one small core rule related to projectile movement.
    """
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=2.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=2.0)
    
    # Verify that the projectile moved correctly
    # Based on the implementation, it should move by 0.1 * distance * speed in both x and y
    expected_x = initial_x + 2.0 * 0.1 * 2.0
    expected_y = initial_y + 2.0 * 0.1 * 2.0
    
    assert projectile.x == expected_x
    assert projectile.y == expected_y


def test_collision_detection():
    """
    Test that the Collision class can detect collisions between tank and projectile.
    
    This verifies one small core rule related to collision detection.
    """
    # Create a tank and projectile at known positions
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.3, y=0.3, direction=0.0, speed=1.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check if collision is detected (should be true since distance is 0.424 < 0.5)
    result = collision.detect(tank, projectile)
    
    assert result is True


def test_game_state_management():
    """
    Test that the State class can manage game state properly.
    
    This verifies one small core rule related to game state updates.
    """
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Update state
    state.update(score=100, round=2)
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["round"] == 2
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Test resetting state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_method_exists():
    """
    Test that the Game class has a run method that can be called.
    
    This verifies the basic runtime wiring of the main game loop.
    """
    game = Game()
    
    # The method should exist and not raise an exception when called
    # We don't need to test the full execution, just that it exists
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))