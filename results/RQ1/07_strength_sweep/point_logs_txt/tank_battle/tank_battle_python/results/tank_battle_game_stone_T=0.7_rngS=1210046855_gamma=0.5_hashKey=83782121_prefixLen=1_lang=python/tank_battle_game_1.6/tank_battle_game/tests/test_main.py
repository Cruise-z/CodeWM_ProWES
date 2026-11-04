"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement_and_firing():
    """Test that tank movement and firing methods can be called without errors."""
    tank = Tank(position=(5.0, 5.0), direction=45.0)
    
    # These should not raise exceptions
    tank.move()
    tank.fire()


def test_projectile_movement_and_interaction():
    """Test that projectile movement and interaction methods can be called without errors."""
    projectile = Projectile(position=(10.0, 10.0), velocity=(1.0, 1.0))
    
    # These should not raise exceptions
    projectile.move()
    projectile.interact()


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create tanks and projectiles for testing
    tank1 = Tank(position=(0.0, 0.0))
    tank2 = Tank(position=(20.0, 20.0))
    projectile1 = Projectile(position=(5.0, 5.0))
    projectile2 = Projectile(position=(15.0, 15.0))
    
    tanks = [tank1, tank2]
    projectiles = [projectile1, projectile2]
    
    # This should not raise an exception
    result = collision.detect(tanks, projectiles)
    
    # Basic validation - should return a list
    assert isinstance(result, list)


def test_state_update_basic():
    """Test basic game state update functionality."""
    state = State()
    
    # Create some test data
    tank1 = Tank(position=(0.0, 0.0))
    tank2 = Tank(position=(20.0, 20.0))
    projectile1 = Projectile(position=(5.0, 5.0))
    projectile2 = Projectile(position=(15.0, 15.0))
    
    tanks = [tank1, tank2]
    projectiles = [projectile1, projectile2]
    collisions = [(0, 0)]  # Simple collision between first tank and first projectile
    
    # This should not raise an exception and should return a dictionary
    result = state.update(tanks, projectiles, collisions)
    
    assert isinstance(result, dict)
    assert "game_over" in result
    assert "scores" in result
    assert "round_number" in result


def test_main_function_runs():
    """Test that the main function can be executed without errors."""
    # Import main function from Main.py
    from Main import main
    
    # This should not raise an exception
    result = main()
    
    assert result == "Game started successfully"