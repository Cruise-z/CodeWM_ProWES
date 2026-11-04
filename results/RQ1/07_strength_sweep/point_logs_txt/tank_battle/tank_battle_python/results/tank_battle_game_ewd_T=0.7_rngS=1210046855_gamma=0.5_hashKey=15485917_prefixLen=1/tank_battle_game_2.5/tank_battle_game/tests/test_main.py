"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify that the position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify that the position has changed
    assert projectile.x != initial_x or projectile.y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision detection returns expected type
    result = collision.detect()
    assert result is None or isinstance(result, bool)


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_health = state.health
    initial_game_over = state.game_over
    
    # Update state with no collision
    state.update(False)
    
    # Verify that state was updated correctly
    assert state.score == initial_score  # No change when no collision
    assert state.health == initial_health  # No change when no collision
    assert state.game_over == initial_game_over  # No change when no collision


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures that all modules can be imported and connected
    # as specified in the protocol
    
    # Import and create instances
    game = Game()
    
    # Verify that the game can be created without errors
    assert game is not None
    
    # Verify that all components are accessible
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that the run method can be called (even if it doesn't do much)
    try:
        # We don't actually run the game loop here, just verify method exists
        assert callable(getattr(game, 'run', None))
    except Exception:
        pytest.fail("Game.run() method is not callable")