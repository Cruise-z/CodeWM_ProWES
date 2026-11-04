"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert game._tank is not None
    assert game._projectile is None
    assert game._collision is not None
    assert game._state is not None


def test_tank_initialization():
    """Test that the Tank class can be initialized properly."""
    tank = Tank()
    
    # Verify initial state
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._health == 100
    assert tank._can_fire_flag is True


def test_projectile_initialization():
    """Test that the Projectile class can be initialized properly."""
    projectile = Projectile(10.0, 20.0)
    
    # Verify initial state
    assert projectile._x == 10.0
    assert projectile._y == 20.0
    assert projectile._speed == 5.0
    assert projectile._active is True


def test_collision_detection():
    """Test the basic collision detection functionality."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(5.0, 5.0)
    
    # Test collision detection with a projectile that should collide
    result = collision.detect(tank, projectile)
    assert result is True  # Should collide based on our simplified logic


def test_state_update():
    """Test that the State class can update game state properly."""
    state = State()
    tank = Tank()
    projectile = Projectile(10.0, 10.0)
    
    # Test state update with an active projectile
    state.update(tank, projectile)
    
    # Verify that state was updated
    assert state._game_over is False
    assert state._score == 0  # No inactive projectiles yet


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    
    # Verify tank cannot fire again until reset
    assert tank._can_fire_flag is False


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile._x == initial_x + projectile._speed


def test_projectile_interaction():
    """Test that the Projectile can interact with environment."""
    projectile = Projectile(0.0, 0.0)
    
    # Initially active
    assert projectile.is_active() is True
    
    # Interact
    projectile.interact()
    
    # Should no longer be active
    assert projectile.is_active() is False


def test_game_run_integration():
    """Integration test for the main game loop."""
    game = Game()
    
    # Run one iteration of the game loop
    # This tests that all components can work together without errors
    try:
        # Just test that it doesn't crash
        # We don't actually call run() since that would be an infinite loop
        assert game._tank is not None
        assert game._collision is not None
        assert game._state is not None
        assert game._projectile is None  # Initially no projectile
        
        # Test tank movement
        game._tank.move()
        assert game._tank._x == 1.0
        assert game._tank._y == 1.0
        
        # Test firing
        if game._tank.can_fire():
            game._projectile = game._tank.fire()
        
        # Test projectile movement if created
        if game._projectile is not None:
            game._projectile.move()
            assert game._projectile._x == 5.0  # 0.0 + 5.0
            
        # Test collision detection (should not detect anything in simple case)
        if game._projectile is not None:
            collision_result = game._collision.detect(game._tank, game._projectile)
            assert collision_result is True  # Based on our simplified logic
            
        # Test state update
        game._state.update(game._tank, game._projectile)
        
        # All operations completed without exception
        assert True
        
    except Exception as e:
        pytest.fail(f"Game integration test failed with exception: {e}")