"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly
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


def test_tank_movement():
    """Test that the Tank class can perform movement."""
    tank = Tank()
    
    # Initially, tank should be at position (0.0, 0.0)
    assert tank._position == (0.0, 0.0)
    
    # Move the tank
    tank.move()
    
    # Position should remain the same in this basic implementation
    assert tank._position == (0.0, 0.0)


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Initially, tank should not be firing
    assert tank._is_firing is False
    
    # Fire the tank
    tank.fire()
    
    # Tank should now be firing
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Initially, projectile should be at position (0.0, 0.0)
    assert projectile._position == (0.0, 0.0)
    
    # Move the projectile
    projectile.move()
    
    # Position should remain the same in this basic implementation
    assert projectile._position == (0.0, 0.0)


def test_projectile_interaction():
    """Test that the Projectile class can interact with environment."""
    projectile = Projectile()
    
    # Initially, projectile should not be active
    assert projectile._is_active is False
    
    # Activate the projectile
    projectile._is_active = True
    
    # Interact with environment
    projectile.interact()
    
    # Projectile should still be active after interaction
    assert projectile._is_active is True


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Collision detection should return False in this basic implementation
    result = collision.detect()
    assert result is False


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Initial game data should have default values
    assert state._game_data["score"] == 0
    assert state._game_data["health"] == 100
    assert state._game_data["level"] == 1
    assert state._game_data["game_over"] is False
    
    # Update the state
    state.update()
    
    # State should remain consistent after update
    assert state._game_data["score"] == 0
    assert state._game_data["health"] == 100
    assert state._game_data["level"] == 1
    assert state._game_data["game_over"] is False


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # Running the game should not raise any exceptions
    try:
        game.run()
        assert True  # If no exception is raised, test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")