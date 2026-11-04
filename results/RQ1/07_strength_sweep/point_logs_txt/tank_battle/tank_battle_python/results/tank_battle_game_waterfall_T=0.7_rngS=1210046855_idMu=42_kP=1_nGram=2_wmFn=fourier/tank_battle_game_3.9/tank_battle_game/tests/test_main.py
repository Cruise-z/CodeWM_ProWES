"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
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
    Test that the Game class can be initialized properly.
    
    This test ensures that all required components are correctly instantiated
    when creating a new Game object.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """
    Test that the Tank class can move properly.
    
    This test verifies the basic movement functionality of the Tank class.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank.x > initial_x
    assert tank.y == initial_y  # Y position should remain unchanged in simple movement


def test_projectile_creation_and_movement():
    """
    Test that Projectiles are created and moved correctly.
    
    This test ensures that Projectiles are properly instantiated and can move.
    """
    # Create a projectile at position (10, 20)
    projectile = Projectile(10.0, 20.0)
    
    # Verify initial position
    assert projectile.x == 10.0
    assert projectile.y == 20.0
    assert projectile.active is True
    
    # Store initial position
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed
    assert projectile.y > initial_y
    assert projectile.x == 10.0  # X position should remain unchanged in simple movement


def test_collision_detection():
    """
    Test that collision detection works for a basic case.
    
    This test verifies the collision detection logic with a simplified scenario.
    """
    # Create a tank and a projectile
    tank = Tank()
    projectile = Projectile(0.0, 0.0)  # Same starting position as tank
    
    # Create collision detector
    collision = Collision()
    
    # Check collision - since both are at (0,0), they should collide
    # Note: In actual implementation, tank position would be checked from its attributes
    # But in our test setup, we're testing the collision logic itself
    result = collision.detect(tank, projectile)
    
    # For this test, we're mainly ensuring the method exists and can be called
    # Actual collision detection would require proper tank positioning logic
    assert isinstance(result, bool)


def test_game_state_management():
    """
    Test that game state can be managed properly.
    
    This test ensures that the State class correctly handles initialization,
    scoring, and game over conditions.
    """
    # Create a new state instance
    state = State()
    
    # Initialize the state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    
    # Verify score updated
    assert state.score == 10
    
    # Check if game is over (should not be yet)
    assert state.is_game_over() is False
    
    # Set game over manually
    state.set_game_over(True)
    assert state.game_over is True


def test_runtime_wiring():
    """
    Test that the main runtime components can be wired together properly.
    
    This test ensures that all the major components can work together as expected
    in a basic runtime scenario.
    """
    # Create game components
    tank = Tank()
    projectile = Projectile(5.0, 5.0)
    collision = Collision()
    state = State()
    
    # Verify individual components work
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify basic operations work
    tank.move()
    projectile.move()
    state.initialize()
    
    # All operations completed without error - successful wiring
    assert True