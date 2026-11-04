"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works and validates one small core rule
from the game's domain logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_firing_and_projectile_creation() -> None:
    """Test that tank can fire and create a projectile."""
    game = Game()
    
    # Initially no projectile
    assert game.projectile is None
    
    # Tank should be able to fire
    assert game.tank.can_fire()
    
    # Fire the tank
    projectile = game.tank.fire()
    
    # Verify projectile creation
    assert isinstance(projectile, Projectile)
    assert projectile.x == game.tank.x
    assert projectile.y == game.tank.y
    assert projectile.direction == game.tank.direction
    
    # Tank should not be able to fire immediately after
    assert not game.tank.can_fire()


def test_collision_detection_basic() -> None:
    """Test basic collision detection functionality."""
    # Create tank at origin
    tank = Tank(x=0.0, y=0.0)
    
    # Create projectile at same position (should collide)
    projectile = Projectile(x=0.0, y=0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test with projectiles that should not collide
    projectile_far = Projectile(x=20.0, y=0.0)
    result = collision.detect(tank, projectile_far)
    assert result is False


def test_game_state_update() -> None:
    """Test that game state can be updated."""
    state = State()
    
    # Initial state
    initial_score = state.get_score()
    assert initial_score == 0
    
    # Update state
    state.update()
    
    # Score should have increased
    updated_score = state.get_score()
    assert updated_score == 10


def test_projectile_activation_deactivation() -> None:
    """Test projectile activation and deactivation."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Initially active
    assert projectile.is_active() is True
    
    # Deactivate projectile
    projectile.deactivate()
    
    # Should now be inactive
    assert projectile.is_active() is False


def test_runtime_wiring() -> None:
    """Test that all components can be imported and used together."""
    # Import and create instances to ensure proper wiring
    game = Game()
    
    # Verify all components can be accessed through game
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify game loop steps can be executed without errors
    try:
        # This simulates running one game tick
        game.run()
        # If we reach here without exception, wiring is correct
        assert True
    except Exception as e:
        pytest.fail(f"Runtime wiring failed: {e}")