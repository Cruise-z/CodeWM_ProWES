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


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank._x == initial_x + 1.0
    assert tank._y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank class can fire projectiles properly."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify that the tank cannot fire again until reset
    assert tank.can_fire() is False


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile._x
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed
    assert projectile._x == initial_x + 2.0
    assert projectile._y == initial_y + 2.0


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    # Create a tank at origin
    tank = Tank()
    
    # Create a projectile at the same position
    projectile = Projectile(0.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Detect collision
    result = collision.detect(tank, projectile)
    
    # Verify collision was detected
    assert result is not None
    assert result == (0.0, 0.0)


def test_state_update_with_collision():
    """Test that the State class can update correctly when a collision occurs."""
    # Create state manager
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Update state with a collision
    state.update((1.0, 1.0))
    
    # Verify score increased
    assert state.get_score() == 1
    
    # Verify game is not over (as per current implementation)
    assert state.is_game_over() is False


def test_game_run_integration():
    """Integration test that verifies the main game loop works correctly."""
    # Create a game instance
    game = Game()
    
    # Run one iteration of the game loop
    # Note: This test focuses on ensuring components can work together,
    # not testing actual gameplay behavior
    game._tank.move()
    
    # Fire projectile
    game._projectile = game._tank.fire()
    
    # Move projectile if it exists
    if game._projectile is not None:
        game._projectile.move()
        game._projectile.interact()
        
        # Detect collision
        collision_result = game._collision.detect(game._tank, game._projectile)
        
        # Update game state
        game._state.update(collision_result)
        
        # Destroy projectile if needed
        if game._projectile is not None and game._projectile.is_destroyed():
            game._projectile = None
    
    # Verify that we can access all components without errors
    assert game._tank is not None
    assert game._collision is not None
    assert game._state is not None
    assert game._projectile is None  # Projectile should be destroyed after collision in this simplified version