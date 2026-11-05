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
    """Test that the Game object can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can be moved."""
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    
    # Call move method - should not raise any exceptions
    tank.move()
    
    # Position should remain unchanged in this simple implementation
    assert tank._position == (1.0, 1.0)


def test_projectile_movement():
    """Test that the Projectile can be moved."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Store original position
    original_position = projectile._position
    
    # Call move method
    projectile.move()
    
    # Position should have changed according to velocity
    expected_position = (1.0, 1.0)
    assert projectile._position == expected_position


def test_collision_detection():
    """Test that collision detection works correctly."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    collision = Collision()
    
    # Test collision when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_update():
    """Test that game state can be updated."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['health'] == 100
    assert initial_state['round'] == 1
    assert initial_state['game_over'] is False
    
    # Update state
    state.update()
    
    # State should have been updated
    updated_state = state.get_state()
    assert updated_state['round'] == 2  # Round should have incremented
    
    # Test score increment
    state.increment_score(10)
    assert state.get_state()['score'] == 10
    
    # Test health update
    state.update_health(-20)
    assert state.get_state()['health'] == 80


def test_runtime_wiring():
    """Test basic runtime wiring by running the game orchestration."""
    # This test ensures that all components can work together without errors
    game = Game()
    
    # Call the main methods that would be executed in the game loop
    # These should not raise any exceptions
    game._tank.move()
    game._tank.fire()
    game._projectile.move()
    game._projectile.interact()
    game._collision.detect(game._tank, game._projectile)
    game._state.update()
    
    # Verify that the state was updated
    assert game._state.get_state()['round'] == 2