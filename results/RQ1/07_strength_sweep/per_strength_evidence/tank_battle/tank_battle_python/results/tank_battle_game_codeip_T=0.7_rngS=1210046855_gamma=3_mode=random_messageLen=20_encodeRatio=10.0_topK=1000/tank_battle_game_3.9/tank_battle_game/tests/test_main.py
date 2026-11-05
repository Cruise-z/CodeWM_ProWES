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
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._x != initial_x
    assert tank._y != initial_y


def test_tank_firing():
    """Test that the Tank class can fire projectiles correctly."""
    tank = Tank()
    
    # Initially tank should be able to fire
    assert tank.can_fire()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    
    # Tank should now be on cooldown
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move correctly."""
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x, initial_y = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    new_x, new_y = projectile.get_position()
    assert new_x != initial_x
    assert new_y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Test collision detection (should fail with default settings)
    result = collision.detect(tank, projectile)
    assert isinstance(result, bool)


def test_game_state_update():
    """Test that the State class can update correctly."""
    state = State()
    
    # Store initial state
    initial_score = state._score
    initial_level = state._level
    
    # Update state
    state.update()
    
    # Verify state changed
    assert state._score == initial_score + 1
    assert state._level == initial_level


def test_runtime_wiring():
    """Test basic runtime wiring by running a simple game cycle."""
    # This test ensures the main components can work together
    game = Game()
    
    # Run one cycle of the game
    # Note: This is a simplified test that doesn't actually run the full game loop
    # but verifies that the components can be called without errors
    try:
        # These calls should not raise exceptions
        game._tank.move()
        game._tank.can_fire()
        game._state.update()
        game._collision.detect(game._tank, game._projectile)
        game._state.get_state()
        assert True  # If we reach here, no exceptions were raised
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed with exception: {e}")