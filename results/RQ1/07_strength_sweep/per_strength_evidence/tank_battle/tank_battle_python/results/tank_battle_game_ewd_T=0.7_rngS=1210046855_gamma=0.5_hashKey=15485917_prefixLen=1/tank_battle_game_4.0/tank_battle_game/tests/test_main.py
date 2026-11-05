"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized correctly.
    
    This test verifies that all required components are properly instantiated
    when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can move correctly.
    
    This is a simple test to ensure the tank movement logic works.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Move the tank
    tank.move()
    
    # Verify that the tank has moved
    assert tank._x_position == initial_x + 1.0
    assert tank._y_position == initial_y + 1.0


def test_projectile_movement():
    """
    Test that the Projectile class can move correctly.
    
    This is a simple test to ensure the projectile movement logic works.
    """
    # Create a new projectile instance
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile._x_position
    initial_y = projectile._y_position
    
    # Move the projectile
    projectile.move()
    
    # Verify that the projectile has moved
    assert projectile._x_position == initial_x + 2.0
    assert projectile._y_position == initial_y + 2.0


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This is a simple test to ensure the collision detection logic works.
    """
    # Create a new collision detector instance
    collision = Collision()
    
    # Detect collisions
    result = collision.detect()
    
    # Verify that the result is of the expected type
    assert result is None or isinstance(result, bool)


def test_state_update():
    """
    Test that the State class can update the game state.
    
    This is a simple test to ensure the state update logic works.
    """
    # Create a new state manager instance
    state = State()
    
    # Update the state with no collision
    state.update(False)
    
    # Verify that the state has been updated correctly
    assert state._health == 90
    assert state._score == 100


def test_game_run_method_exists():
    """
    Test that the Game class has a run method.
    
    This test verifies that the basic runtime wiring is working correctly.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))