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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game is running"


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x, initial_y = tank.get_position()
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Check that position has changed
    new_x, new_y = tank.get_position()
    assert new_x != initial_x or new_y != initial_y


def test_projectile_activation():
    """Test that the Projectile class can be activated correctly."""
    projectile = Projectile()
    
    # Initially, projectile should be inactive
    assert not projectile.is_active()
    
    # Activate the projectile
    projectile.activate()
    
    # Check that it's now active
    assert projectile.is_active()


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Create a projectile at the same position
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Activate the projectile
    projectile.activate()
    
    # Create collision detector
    collision = Collision()
    
    # Detect collision - should be true since they're at the same position
    collision_result = collision.detect(tank, projectile)
    assert collision_result is True


def test_state_update_on_collision():
    """Test that the State class updates correctly when a collision is detected."""
    state = State()
    
    # Initial score should be 0
    assert state.get_score() == 0
    
    # Update state with collision detected
    state.update(collision_detected=True)
    
    # Score should have increased by 10
    assert state.get_score() == 10
    
    # Update state with no collision
    state.update(collision_detected=False)
    
    # Score should remain the same
    assert state.get_score() == 10


def test_runtime_wiring():
    """Test that all modules can be imported and work together as expected."""
    # Import all necessary modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all instances were created successfully
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Test basic functionality
    assert game.run() == "Game is running"