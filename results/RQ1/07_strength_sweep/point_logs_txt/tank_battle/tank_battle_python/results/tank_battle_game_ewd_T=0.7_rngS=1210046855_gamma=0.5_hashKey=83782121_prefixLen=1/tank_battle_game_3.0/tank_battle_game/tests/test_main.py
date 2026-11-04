"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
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
    
    # Verify that all components are properly initialized
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Store initial position
    initial_position = tank.get_position()
    
    # Move the tank
    tank.move(5.0)
    
    # Check that position changed
    new_position = tank.get_position()
    assert new_position != initial_position
    assert new_position[0] == 5.0  # Moving forward along x-axis
    assert new_position[1] == 0.0  # No change along y-axis


def test_projectile_firing():
    """Test that the Projectile can be fired correctly."""
    projectile = Projectile()
    
    # Initially inactive
    assert not projectile.is_active()
    
    # Fire projectile
    projectile.fire((10.0, 10.0), 45.0)
    
    # Should be active now
    assert projectile.is_active()
    
    # Check position and direction
    assert projectile.get_position() == (10.0, 10.0)
    

def test_collision_detection():
    """Test that collision detection works between tank and projectile."""
    # Create tank and projectile
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(5.0, 0.0), direction=0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check collision (should be true since distance is 5, less than default 10)
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_update():
    """Test that state updates work correctly."""
    # Create game components
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    projectile = Projectile(position=(5.0, 0.0), direction=0.0)
    collision = Collision()
    state = State()
    
    # Update state
    state_result = state.update(tank, projectile, collision)
    
    # Check that score increased due to collision
    assert state_result["score"] == 100
    assert state_result["round"] == 2  # Round should have incremented
    assert not state_result["game_over"]  # Game should not be over yet


def test_runtime_wiring():
    """Test basic runtime wiring by running the game loop."""
    # This test simulates the basic runtime behavior
    game = Game()
    
    # Call run method (this would normally start the game loop)
    # We're testing that it doesn't raise an exception
    try:
        game.run()
        assert True  # If no exception, test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_game_components_are_properly_connected():
    """Test that all game components are properly wired together."""
    # Create game instance
    game = Game()
    
    # Verify each component exists and is the right type
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify they can be accessed through their methods
    assert game._tank.get_position() == (0.0, 0.0)
    assert game._projectile.is_active() is False
    assert game._collision.get_collision_distance() == 10.0
    assert game._state.get_score() == 0
    assert game._state.get_round() == 1