"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as per the protocol requirements.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly instantiated in the Game class."""
    game = Game()
    
    # Verify that all components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank()
    
    # Store initial position
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move()
    
    # Check that position changed
    new_pos = tank.get_position()
    assert new_pos != initial_pos
    assert new_pos[0] > initial_pos[0]  # X coordinate should increase


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank()
    
    # Fire the tank
    result = tank.fire()
    
    # Check that firing returned expected result
    assert result == "Tank fired a projectile"


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile()
    
    # Set initial position and velocity
    projectile.set_position(0.0, 0.0)
    projectile.set_velocity(1.0, 1.0)
    
    # Store initial position
    initial_pos = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Check that position changed
    new_pos = projectile.get_position()
    assert new_pos != initial_pos
    assert new_pos[0] > initial_pos[0]  # X coordinate should increase
    assert new_pos[1] > initial_pos[1]  # Y coordinate should increase


def test_projectile_activation():
    """Test projectile activation functionality."""
    projectile = Projectile()
    
    # Initially projectile should be inactive
    assert not projectile.is_active()
    
    # Activate the projectile
    projectile.activate()
    
    # Check that it's now active
    assert projectile.is_active()
    
    # Deactivate it again
    projectile.deactivate()
    
    # Check that it's now inactive
    assert not projectile.is_active()


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test that collision object can be created
    assert collision is not None
    assert isinstance(collision, Collision)


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Test initial state
    assert state.get_score() == 0
    assert state.get_lives() == 3
    assert not state.is_game_over()
    
    # Update state with a collision result
    collision_result = ("tank_projectile_collision", (0.0, 0.0))
    state.update(collision_result)
    
    # Check that state updated correctly
    assert state.get_score() == 10
    assert state.get_lives() == 2
    assert not state.is_game_over()
    
    # Update again to make game over
    state.update(collision_result)
    state.update(collision_result)
    
    # Check that game is now over
    assert state.is_game_over()


def test_game_run_method():
    """Test that the game run method executes without errors (basic test)."""
    game = Game()
    
    # This should not raise any exceptions
    # We're doing a basic smoke test here
    result = game.run()
    
    # For our simple implementation, it should return "Game Over"
    # since we have a break statement in the run method
    assert result == "Game Over"