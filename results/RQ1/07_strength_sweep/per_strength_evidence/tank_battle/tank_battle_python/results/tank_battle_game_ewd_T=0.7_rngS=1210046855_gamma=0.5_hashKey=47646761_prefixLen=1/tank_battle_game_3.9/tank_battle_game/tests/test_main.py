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
    
    # Check that all components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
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
    assert new_pos[0] > initial_pos[0]  # X position should increase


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
    assert new_pos[0] > initial_pos[0]  # X position should increase
    assert new_pos[1] > initial_pos[1]  # Y position should increase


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
    
    # Test detection returns None when no collision occurs
    # (This will depend on actual tank/projectile positions)
    result = collision.detect()
    # We're not testing the exact logic here since it's mocked,
    # but we ensure it doesn't crash and returns appropriate type
    assert result is None or isinstance(result, tuple)


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Test initial state
    assert state.get_score() == 0
    assert not state.is_game_over()
    
    # Update state with no collision
    state.update(None)
    
    # Score should remain unchanged
    assert state.get_score() == 0
    
    # Update state with a collision
    state.update(("tank", "projectile"))
    
    # Score should have increased
    assert state.get_score() == 10
    
    # Set game over
    state.set_game_over(True)
    
    # Check game over status
    assert state.is_game_over()


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    # Note: The run method has a break statement to prevent infinite loops
    # in the current implementation, so it will exit after one iteration
    try:
        result = game.run()
        # Result should be either None (for continuing) or "Game Over"
        assert result is None or result == "Game Over"
    except Exception as e:
        pytest.fail(f"Game run method raised exception: {e}")